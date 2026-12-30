package com.wtn.agriculture.auth;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneId;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.HexFormat;
import java.util.concurrent.atomic.AtomicReference;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Primary;
import org.springframework.http.MediaType;
import jakarta.servlet.http.Cookie;
import org.springframework.test.web.servlet.MockMvc;
import com.wtn.agriculture.auth.model.UserAccount;
import com.wtn.agriculture.auth.repository.RefreshTokenRepository;
import com.wtn.agriculture.auth.repository.RevokedAccessTokenRepository;
import com.wtn.agriculture.auth.repository.UserAccountRepository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:auth-test;MODE=MySQL;DB_CLOSE_DELAY=-1;DATABASE_TO_LOWER=TRUE",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "spring.jpa.hibernate.ddl-auto=create-drop",
        "spring.flyway.enabled=false",
        "eureka.client.enabled=false",
        "spring.cloud.discovery.enabled=false",
        "auth.jwt.secret=unit-test-only-key-with-more-than-thirty-two-bytes",
        "auth.jwt.issuer=agriculture-marketplace-test",
        "auth.jwt.access-ttl=PT5M",
        "auth.jwt.refresh-ttl=PT1H",
        "auth.admin.bootstrap-enabled=true",
        "AUTH_ADMIN_EMAIL=admin@test.invalid",
        "AUTH_ADMIN_FULL_NAME=Test Administrator",
        "AUTH_ADMIN_PASSWORD=Test-Only-Admin-Password-4289"
})
@AutoConfigureMockMvc
@Import(AuthenticationIntegrationTest.TestClockConfiguration.class)
class AuthenticationIntegrationTest {
    private static final String ADMIN_EMAIL = "admin@test.invalid";
    private static final String ADMIN_PASSWORD = "Test-Only-Admin-Password-4289";
    private static final Instant BASE_TIME = Instant.parse("2026-01-10T12:00:00Z");

    @Autowired MockMvc mvc;
    @Autowired ObjectMapper mapper;
    @Autowired UserAccountRepository users;
    @Autowired RefreshTokenRepository refreshTokens;
    @Autowired RevokedAccessTokenRepository revokedTokens;
    @Autowired MutableClock clock;

    @BeforeEach
    void cleanTestAccountsAndResetClock() {
        clock.set(BASE_TIME);
        revokedTokens.deleteAll();
        refreshTokens.deleteAll();
        users.findAll().stream()
                .filter(user -> !user.getEmail().equals(ADMIN_EMAIL))
                .forEach(users::delete);
    }

    @Test
    void registersFarmerWithBcryptAndReturnsTokens() throws Exception {
        var result = registerResult("farmer@test.invalid", "FARMER");
        JsonNode response = parse(result, mapper);
        UserAccount stored = users.findByEmail("farmer@test.invalid").orElseThrow();
        assertThat(stored.getPasswordHash()).startsWith("$2a$12$").isNotEqualTo("Farmer-Password-1234");
        assertThat(response.has("refreshToken")).isFalse();
        String cookieHeader = result.getResponse().getHeader("Set-Cookie");
        assertThat(cookieHeader).contains("agri_refresh=").contains("HttpOnly").contains("Secure").contains("SameSite=Strict").contains("Path=/api/auth");
        assertThat(refreshTokens.count()).isEqualTo(1);
        String rawRefresh = cookieValue(result);
        String storedHash = refreshTokens.findAll().getFirst().getTokenHash();
        assertThat(storedHash).isEqualTo(sha256(rawRefresh)).isNotEqualTo(rawRefresh);
        assertThat(stored.getRoles()).extracting(Enum::name).containsExactly("FARMER");
    }

    @Test
    void rejectsDuplicateRegistrationAndPublicAdminRegistration() throws Exception {
        register("duplicate@test.invalid", "CUSTOMER");
        mvc.perform(post("/api/auth/register").contentType(MediaType.APPLICATION_JSON)
                        .content(registrationJson("duplicate@test.invalid", "CUSTOMER")))
                .andExpect(status().isConflict()).andExpect(jsonPath("$.status").value(409));
        mvc.perform(post("/api/auth/register").contentType(MediaType.APPLICATION_JSON)
                        .content(registrationJson("public-admin@test.invalid", "ADMIN")))
                .andExpect(status().isForbidden());
        assertThat(users.findByEmail("public-admin@test.invalid")).isEmpty();
    }

    @Test
    void validatesRegistrationFieldsAndPublishesOpenApiWithoutAuthentication() throws Exception {
        mvc.perform(post("/api/auth/register").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"fullName\":\"\",\"email\":\"not-an-email\",\"password\":\"short\",\"role\":\"FARMER\"}"))
                .andExpect(status().isBadRequest()).andExpect(jsonPath("$.status").value(400));
        mvc.perform(get("/api/auth/v3/api-docs"))
                .andExpect(status().isOk()).andExpect(jsonPath("$.info.title").isNotEmpty());
    }

    @Test
    void authenticatesValidCredentialsAndRejectsInvalidCredentials() throws Exception {
        register("login@test.invalid", "CUSTOMER");
        mvc.perform(post("/api/auth/login").contentType(MediaType.APPLICATION_JSON)
                        .content(loginJson("login@test.invalid", "Customer-Password-1234")))
                .andExpect(status().isOk()).andExpect(jsonPath("$.accessToken").isNotEmpty());
        mvc.perform(post("/api/auth/login").contentType(MediaType.APPLICATION_JSON)
                        .content(loginJson("login@test.invalid", "Wrong-Password-1234")))
                .andExpect(status().isUnauthorized()).andExpect(jsonPath("$.message").value("Email or password is incorrect."));
    }

    @Test
    void rotatesRefreshTokensAndRejectsReplay() throws Exception {
        var initialResult = registerResult("rotate@test.invalid", "FARMER");
        String previous = cookieValue(initialResult);
        var rotatedResult = mvc.perform(post("/api/auth/refresh").cookie(new Cookie("agri_refresh", previous)))
                .andExpect(status().isOk()).andReturn();
        JsonNode rotated = parse(rotatedResult, mapper);
        String replacement = cookieValue(rotatedResult);
        assertThat(rotated.has("refreshToken")).isFalse();
        assertThat(replacement).isNotEqualTo(previous);
        mvc.perform(post("/api/auth/refresh").cookie(new Cookie("agri_refresh", previous)))
                .andExpect(status().isUnauthorized());
        mvc.perform(post("/api/auth/refresh").cookie(new Cookie("agri_refresh", replacement)))
                .andExpect(status().isOk());
    }

    @Test
    void logoutRevokesRefreshAndCurrentAccessTokens() throws Exception {
        var registered = registerResult("logout@test.invalid", "CUSTOMER");
        JsonNode response = parse(registered, mapper);
        String access = response.path("accessToken").asText();
        String refresh = cookieValue(registered);
        var logout = mvc.perform(post("/api/auth/logout").header("Authorization", "Bearer " + access)
                        .cookie(new Cookie("agri_refresh", refresh)))
                .andExpect(status().isOk()).andReturn();
        assertThat(logout.getResponse().getHeader("Set-Cookie")).contains("Max-Age=0").contains("HttpOnly").contains("Secure");
        mvc.perform(get("/api/auth/me").header("Authorization", "Bearer " + access))
                .andExpect(status().isUnauthorized());
        mvc.perform(post("/api/auth/refresh").cookie(new Cookie("agri_refresh", refresh)))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void enforcesFarmerCustomerAdminAndAnonymousAccess() throws Exception {
        mvc.perform(get("/api/auth/me")).andExpect(status().isUnauthorized());
        JsonNode farmer = register("role-farmer@test.invalid", "FARMER");
        JsonNode customer = register("role-customer@test.invalid", "CUSTOMER");
        JsonNode admin = parse(mvc.perform(post("/api/auth/login").contentType(MediaType.APPLICATION_JSON)
                        .content(loginJson(ADMIN_EMAIL, ADMIN_PASSWORD))).andExpect(status().isOk()).andReturn(), mapper);

        mvc.perform(get("/api/auth/farmers/protected").header("Authorization", bearer(farmer)))
                .andExpect(status().isOk());
        mvc.perform(get("/api/auth/farmers/protected").header("Authorization", bearer(customer)))
                .andExpect(status().isForbidden());
        mvc.perform(get("/api/auth/customers/protected").header("Authorization", bearer(customer)))
                .andExpect(status().isOk());
        mvc.perform(get("/api/auth/admin/protected").header("Authorization", bearer(farmer)))
                .andExpect(status().isForbidden());
        mvc.perform(get("/api/auth/admin/protected").header("Authorization", bearer(admin)))
                .andExpect(status().isOk());
    }

    @Test
    void onlyAnAdminCanCreateAnotherAdmin() throws Exception {
        JsonNode customer = register("not-admin@test.invalid", "CUSTOMER");
        mvc.perform(post("/api/auth/admin/users").header("Authorization", bearer(customer))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"fullName\":\"Blocked Admin\",\"email\":\"blocked@test.invalid\",\"password\":\"Blocked-Admin-Password-1234\"}"))
                .andExpect(status().isForbidden());
        JsonNode admin = parse(mvc.perform(post("/api/auth/login").contentType(MediaType.APPLICATION_JSON)
                        .content(loginJson(ADMIN_EMAIL, ADMIN_PASSWORD))).andExpect(status().isOk()).andReturn(), mapper);
        mvc.perform(post("/api/auth/admin/users").header("Authorization", bearer(admin))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"fullName\":\"Second Admin\",\"email\":\"second-admin@test.invalid\",\"password\":\"Second-Admin-Password-1234\"}"))
                .andExpect(status().isCreated()).andExpect(jsonPath("$.user.roles[0]").value("ADMIN"));
    }

    @Test
    void rejectsExpiredJwtAccessToken() throws Exception {
        JsonNode farmer = register("expired@test.invalid", "FARMER");
        clock.advance(Duration.ofMinutes(6));
        mvc.perform(get("/api/auth/me").header("Authorization", bearer(farmer)))
                .andExpect(status().isUnauthorized());
    }

    private JsonNode register(String email, String role) throws Exception {
        return parse(registerResult(email, role), mapper);
    }

    private org.springframework.test.web.servlet.MvcResult registerResult(String email, String role) throws Exception {
        return mvc.perform(post("/api/auth/register").contentType(MediaType.APPLICATION_JSON)
                        .content(registrationJson(email, role))).andExpect(status().isCreated()).andReturn();
    }

    private String cookieValue(org.springframework.test.web.servlet.MvcResult result) {
        String header = result.getResponse().getHeader("Set-Cookie");
        assertThat(header).isNotNull().startsWith("agri_refresh=");
        return header.substring("agri_refresh=".length(), header.indexOf(';'));
    }

    private String registrationJson(String email, String role) throws Exception {
        return mapper.writeValueAsString(java.util.Map.of("fullName", "Test Account", "email", email,
                "password", role.equals("CUSTOMER") ? "Customer-Password-1234" : "Farmer-Password-1234", "role", role));
    }

    private String loginJson(String email, String password) throws Exception {
        return mapper.writeValueAsString(java.util.Map.of("email", email, "password", password));
    }

    private String bearer(JsonNode authResponse) {
        return "Bearer " + authResponse.path("accessToken").asText();
    }

    private static String sha256(String token) throws Exception {
        return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(token.getBytes(StandardCharsets.UTF_8)));
    }

    private static JsonNode parse(org.springframework.test.web.servlet.MvcResult result, ObjectMapper mapper) throws Exception {
        return mapper.readTree(result.getResponse().getContentAsByteArray());
    }

    @TestConfiguration
    static class TestClockConfiguration {
        @Bean
        @Primary
        MutableClock mutableAuthClock() {
            return new MutableClock(BASE_TIME);
        }
    }

    static class MutableClock extends Clock {
        private final AtomicReference<Instant> now;
        MutableClock(Instant initial) { this.now = new AtomicReference<>(initial); }
        void set(Instant instant) { now.set(instant); }
        void advance(Duration duration) { now.updateAndGet(instant -> instant.plus(duration)); }
        @Override public ZoneId getZone() { return ZoneId.of("UTC"); }
        @Override public Clock withZone(ZoneId zone) { return this; }
        @Override public Instant instant() { return now.get(); }
    }
}

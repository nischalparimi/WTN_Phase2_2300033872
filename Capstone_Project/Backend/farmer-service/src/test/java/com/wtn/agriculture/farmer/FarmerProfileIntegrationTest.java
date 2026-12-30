package com.wtn.agriculture.farmer;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors;
import org.springframework.test.web.servlet.MockMvc;
import com.wtn.agriculture.farmer.repository.FarmerProfileRepository;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(properties={"spring.datasource.url=jdbc:h2:mem:farmer-test;MODE=MySQL;DB_CLOSE_DELAY=-1","spring.datasource.driver-class-name=org.h2.Driver","spring.datasource.username=sa","spring.datasource.password=","spring.jpa.hibernate.ddl-auto=create-drop","spring.flyway.enabled=false","eureka.client.enabled=false","spring.cloud.discovery.enabled=false","auth.jwt.secret=farmer-test-key-with-more-than-thirty-two-bytes","auth.jwt.issuer=agriculture-marketplace-auth"})
@AutoConfigureMockMvc
class FarmerProfileIntegrationTest {
    @Autowired MockMvc mvc; @Autowired FarmerProfileRepository profiles;
    @BeforeEach void clear(){profiles.deleteAll();}
    @Test void farmerCanCreateReadUpdateAndDeleteOwnProfile() throws Exception {
        var farmer=jwt().jwt(j->j.subject("farmer@test.invalid").claim("uid",101).claim("roles",java.util.List.of("FARMER"))).authorities(new org.springframework.security.core.authority.SimpleGrantedAuthority("ROLE_FARMER"));
        String body="{\"farmName\":\"Green Acres\",\"location\":\"Nashik\",\"address\":\"Farm Road 1\",\"contact\":\"+91 9999999999\",\"description\":\"Organic vegetables\"}";
        mvc.perform(post("/api/farmers").with(farmer).contentType(MediaType.APPLICATION_JSON).content(body)).andExpect(status().isCreated()).andExpect(jsonPath("$.userId").value(101));
        Long id=profiles.findByUserId(101L).orElseThrow().getId();
        mvc.perform(get("/api/farmers/me").with(farmer)).andExpect(status().isOk()).andExpect(jsonPath("$.farmName").value("Green Acres"));
        mvc.perform(put("/api/farmers/"+id).with(farmer).contentType(MediaType.APPLICATION_JSON).content(body.replace("Green Acres","Green Valley"))).andExpect(status().isOk()).andExpect(jsonPath("$.farmName").value("Green Valley"));
        mvc.perform(delete("/api/farmers/"+id).with(farmer)).andExpect(status().isNoContent());
    }
    @Test void blocksAnotherFarmerAndCustomerAndAllowsAdmin() throws Exception {
        var owner=jwt().jwt(j->j.subject("owner@test.invalid").claim("uid",201).claim("roles",java.util.List.of("FARMER"))).authorities(new org.springframework.security.core.authority.SimpleGrantedAuthority("ROLE_FARMER"));
        var other=jwt().jwt(j->j.subject("other@test.invalid").claim("uid",202).claim("roles",java.util.List.of("FARMER"))).authorities(new org.springframework.security.core.authority.SimpleGrantedAuthority("ROLE_FARMER"));
        var customer=jwt().jwt(j->j.subject("customer@test.invalid").claim("uid",203).claim("roles",java.util.List.of("CUSTOMER"))).authorities(new org.springframework.security.core.authority.SimpleGrantedAuthority("ROLE_CUSTOMER"));
        var admin=jwt().jwt(j->j.subject("admin@test.invalid").claim("uid",204).claim("roles",java.util.List.of("ADMIN"))).authorities(new org.springframework.security.core.authority.SimpleGrantedAuthority("ROLE_ADMIN"));
        String body="{\"farmName\":\"Owner Farm\",\"location\":\"Nashik\",\"address\":\"Farm Road 1\",\"contact\":\"9999999999\"}";
        mvc.perform(post("/api/farmers").with(owner).contentType(MediaType.APPLICATION_JSON).content(body)).andExpect(status().isCreated());
        Long id=profiles.findByUserId(201L).orElseThrow().getId();
        mvc.perform(put("/api/farmers/"+id).with(other).contentType(MediaType.APPLICATION_JSON).content(body)).andExpect(status().isForbidden());
        mvc.perform(get("/api/farmers/me").with(customer)).andExpect(status().isForbidden());
        mvc.perform(put("/api/farmers/"+id).with(admin).contentType(MediaType.APPLICATION_JSON).content(body.replace("Owner Farm","Admin Edit"))).andExpect(status().isOk());
    }
    @Test void validatesProfileFieldsAndRequiresAuthentication() throws Exception {
        mvc.perform(get("/api/farmers/me")).andExpect(status().isUnauthorized());
        mvc.perform(post("/api/farmers").with(jwt().jwt(j->j.subject("x").claim("uid",1).claim("roles",java.util.List.of("FARMER"))).authorities(new org.springframework.security.core.authority.SimpleGrantedAuthority("ROLE_FARMER")))
                .contentType(MediaType.APPLICATION_JSON).content("{\"farmName\":\"\",\"location\":\"\",\"address\":\"\",\"contact\":\"bad\"}"))
                .andExpect(status().isBadRequest());
    }
}

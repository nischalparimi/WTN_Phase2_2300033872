package com.wtn.agriculture.product.security;
import java.nio.charset.StandardCharsets;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.core.DelegatingOAuth2TokenValidator;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtIssuerValidator;
import org.springframework.security.oauth2.jwt.JwtTimestampValidator;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
@Configuration
public class ProductSecurityConfiguration {
    @Bean SecretKey productJwtSecretKey(@Value("${auth.jwt.secret}") String secret){byte[] b=secret.getBytes(StandardCharsets.UTF_8);if(b.length<32)throw new IllegalStateException("AUTH_JWT_SECRET must contain at least 32 UTF-8 bytes.");return new SecretKeySpec(b,"HmacSHA256");}
    @Bean JwtDecoder productJwtDecoder(SecretKey productJwtSecretKey,@Value("${auth.jwt.issuer}") String issuer){NimbusJwtDecoder d=NimbusJwtDecoder.withSecretKey(productJwtSecretKey).macAlgorithm(MacAlgorithm.HS256).build();d.setJwtValidator(new DelegatingOAuth2TokenValidator<>(new JwtIssuerValidator(issuer),new JwtTimestampValidator()));return d;}
    @Bean JwtAuthenticationConverter productJwtAuthenticationConverter(){JwtGrantedAuthoritiesConverter roles=new JwtGrantedAuthoritiesConverter();roles.setAuthoritiesClaimName("roles");roles.setAuthorityPrefix("ROLE_");JwtAuthenticationConverter c=new JwtAuthenticationConverter();c.setJwtGrantedAuthoritiesConverter(roles);return c;}
    @Bean SecurityFilterChain productSecurity(HttpSecurity http,JwtAuthenticationConverter productJwtAuthenticationConverter)throws Exception{http.csrf(csrf->csrf.disable()).sessionManagement(s->s.sessionCreationPolicy(SessionCreationPolicy.STATELESS)).authorizeHttpRequests(a->a.requestMatchers("/actuator/health","/v3/api-docs/**","/api/products/v3/api-docs/**","/api/categories/v3/api-docs/**","/swagger-ui/**","/swagger-ui.html").permitAll().requestMatchers(org.springframework.http.HttpMethod.GET,"/api/products/**","/api/categories/**").permitAll().requestMatchers("/api/products/**").hasAnyRole("FARMER","ADMIN").requestMatchers("/api/categories/**").permitAll().anyRequest().denyAll()).oauth2ResourceServer(o->o.jwt(j->j.jwtAuthenticationConverter(productJwtAuthenticationConverter)));return http.build();}
}

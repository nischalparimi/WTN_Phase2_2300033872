package com.wtn.agriculture.inventory.security;
import java.nio.charset.StandardCharsets;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.oauth2.core.DelegatingOAuth2TokenValidator;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.security.oauth2.server.resource.authentication.*;
import org.springframework.security.web.SecurityFilterChain;
@Configuration public class InventorySecurityConfiguration {
 @Bean SecretKey inventoryJwtKey(@Value("${auth.jwt.secret}") String secret){if(secret.getBytes(StandardCharsets.UTF_8).length<32)throw new IllegalStateException("AUTH_JWT_SECRET must contain at least 32 bytes.");return new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8),"HmacSHA256");}
 @Bean JwtDecoder inventoryJwtDecoder(SecretKey inventoryJwtKey,@Value("${auth.jwt.issuer}") String issuer){NimbusJwtDecoder d=NimbusJwtDecoder.withSecretKey(inventoryJwtKey).macAlgorithm(MacAlgorithm.HS256).build();d.setJwtValidator(new DelegatingOAuth2TokenValidator<>(new JwtIssuerValidator(issuer),new JwtTimestampValidator()));return d;}
 @Bean JwtAuthenticationConverter inventoryJwtConverter(){JwtGrantedAuthoritiesConverter g=new JwtGrantedAuthoritiesConverter();g.setAuthoritiesClaimName("roles");g.setAuthorityPrefix("ROLE_");JwtAuthenticationConverter c=new JwtAuthenticationConverter();c.setJwtGrantedAuthoritiesConverter(g);return c;}
 @Bean SecurityFilterChain inventorySecurity(HttpSecurity h,JwtAuthenticationConverter inventoryJwtConverter)throws Exception{h.csrf(c->c.disable()).sessionManagement(s->s.sessionCreationPolicy(SessionCreationPolicy.STATELESS)).authorizeHttpRequests(a->a.requestMatchers("/actuator/health","/api/inventory/v3/api-docs/**","/swagger-ui/**","/swagger-ui.html").permitAll().anyRequest().authenticated()).oauth2ResourceServer(o->o.jwt(j->j.jwtAuthenticationConverter(inventoryJwtConverter)));return h.build();}
}

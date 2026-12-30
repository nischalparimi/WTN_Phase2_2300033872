package com.wtn.agriculture.product;

import java.util.List;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;
import com.wtn.agriculture.product.repository.ProductCategoryRepository;
import com.wtn.agriculture.product.repository.ProductRepository;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(properties={"spring.datasource.url=jdbc:h2:mem:product-test;MODE=MySQL;DB_CLOSE_DELAY=-1","spring.datasource.driver-class-name=org.h2.Driver","spring.datasource.username=sa","spring.datasource.password=","spring.jpa.hibernate.ddl-auto=create-drop","spring.flyway.enabled=false","eureka.client.enabled=false","spring.cloud.discovery.enabled=false","auth.jwt.secret=product-test-key-with-more-than-thirty-two-bytes","auth.jwt.issuer=agriculture-marketplace-auth","product.image.max-bytes=1024"})
@AutoConfigureMockMvc
class ProductIntegrationTest {
    @Autowired MockMvc mvc; @Autowired ObjectMapper mapper; @Autowired ProductRepository products; @Autowired ProductCategoryRepository categories;
    @BeforeEach void clear(){products.deleteAll();categories.deleteAll();}
    private org.springframework.test.web.servlet.request.RequestPostProcessor farmer(long id){return jwt().jwt(j->j.subject("farmer"+id+"@test.invalid").claim("uid",id).claim("roles",List.of("FARMER"))).authorities(new org.springframework.security.core.authority.SimpleGrantedAuthority("ROLE_FARMER"));}
    private org.springframework.test.web.servlet.request.RequestPostProcessor customer(){return jwt().jwt(j->j.subject("customer@test.invalid").claim("uid",900).claim("roles",List.of("CUSTOMER"))).authorities(new org.springframework.security.core.authority.SimpleGrantedAuthority("ROLE_CUSTOMER"));}
    private org.springframework.test.web.servlet.request.RequestPostProcessor admin(){return jwt().jwt(j->j.subject("admin@test.invalid").claim("uid",901).claim("roles",List.of("ADMIN"))).authorities(new org.springframework.security.core.authority.SimpleGrantedAuthority("ROLE_ADMIN"));}
    private long category() throws Exception {return mapper.readTree(mvc.perform(post("/api/categories").with(admin()).contentType(MediaType.APPLICATION_JSON).content("{\"name\":\"Vegetables\",\"description\":\"Fresh produce\"}")).andExpect(status().isCreated()).andReturn().getResponse().getContentAsByteArray()).path("id").asLong();}
    private String product(long category,String sku){return "{\"categoryId\":"+category+",\"name\":\"Tomato\",\"description\":\"Field grown tomato\",\"price\":12.50,\"unit\":\"kg\",\"sku\":\""+sku+"\"}";}

    @Test void farmerCanCreateSearchUpdateAndDeleteOwnedProduct() throws Exception {
        long category=category(); var owner=farmer(301);
        JsonNode created=mapper.readTree(mvc.perform(post("/api/products").with(owner).contentType(MediaType.APPLICATION_JSON).content(product(category,"TOM-301"))).andExpect(status().isCreated()).andReturn().getResponse().getContentAsByteArray());
        long id=created.path("id").asLong();
        mvc.perform(get("/api/products").param("q","tom").param("categoryId",Long.toString(category)).param("farmerId","301").param("minPrice","10").param("sortBy","price").with(customer()))
                .andExpect(status().isOk()).andExpect(jsonPath("$.totalElements").value(1)).andExpect(jsonPath("$.content[0].name").value("Tomato"));
        mvc.perform(put("/api/products/"+id).with(owner).contentType(MediaType.APPLICATION_JSON).content(product(category,"TOM-301" ).replace("12.50","14.25")))
                .andExpect(status().isOk()).andExpect(jsonPath("$.price").value(14.25));
        mvc.perform(delete("/api/products/"+id).with(owner)).andExpect(status().isNoContent());
    }
    @Test void preventsOtherFarmerEditsAndCustomerWriteAndAllowsAdminEdit() throws Exception {
        long category=category(); var owner=farmer(401); var other=farmer(402);
        JsonNode created=mapper.readTree(mvc.perform(post("/api/products").with(owner).contentType(MediaType.APPLICATION_JSON).content(product(category,"TOM-401"))).andExpect(status().isCreated()).andReturn().getResponse().getContentAsByteArray());
        long id=created.path("id").asLong();
        mvc.perform(put("/api/products/"+id).with(other).contentType(MediaType.APPLICATION_JSON).content(product(category,"TOM-401"))).andExpect(status().isForbidden());
        mvc.perform(post("/api/products").with(customer()).contentType(MediaType.APPLICATION_JSON).content(product(category,"TOM-900"))).andExpect(status().isForbidden());
        mvc.perform(put("/api/products/"+id).with(admin()).contentType(MediaType.APPLICATION_JSON).content(product(category,"TOM-401").replace("Tomato","Admin Tomato"))).andExpect(status().isOk());
    }
    @Test void validatesUploadedImageTypeContentAndSize() throws Exception {
        long category=category(); var owner=farmer(501);
        JsonNode created=mapper.readTree(mvc.perform(post("/api/products").with(owner).contentType(MediaType.APPLICATION_JSON).content(product(category,"TOM-501"))).andExpect(status().isCreated()).andReturn().getResponse().getContentAsByteArray());
        long id=created.path("id").asLong(); byte[] png={(byte)0x89,0x50,0x4e,0x47,0x0d,0x0a,0x1a,0x0a,1,2,3};
        var file=new MockMultipartFile("file","fresh.png","image/png",png);
        mvc.perform(multipart("/api/products/"+id+"/image").file(file).with(owner)).andExpect(status().isOk()).andExpect(jsonPath("$.hasImage").value(true));
        mvc.perform(get("/api/products/"+id+"/image")).andExpect(status().isOk()).andExpect(content().contentType("image/png")).andExpect(content().bytes(png));
        var spoof=new MockMultipartFile("file","fake.png","image/png","not an image".getBytes());
        mvc.perform(multipart("/api/products/"+id+"/image").file(spoof).with(owner)).andExpect(status().isBadRequest());
        var oversized=new MockMultipartFile("file","large.png","image/png",new byte[2048]);
        mvc.perform(multipart("/api/products/"+id+"/image").file(oversized).with(owner)).andExpect(status().isBadRequest());
    }
    @Test void categoryIsPublicForReadAndAdminOnlyForChangesAndPaginationIsValidated() throws Exception {
        mvc.perform(post("/api/categories").with(customer()).contentType(MediaType.APPLICATION_JSON).content("{\"name\":\"Blocked\"}")).andExpect(status().isForbidden());
        category();
        mvc.perform(get("/api/categories").with(customer())).andExpect(status().isOk()).andExpect(jsonPath("$[0].name").value("Vegetables"));
        mvc.perform(get("/api/products").param("size","101")).andExpect(status().isBadRequest());
    }
}

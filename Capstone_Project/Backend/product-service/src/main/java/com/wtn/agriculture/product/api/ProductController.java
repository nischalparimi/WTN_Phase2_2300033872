package com.wtn.agriculture.product.api;
import java.math.BigDecimal;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import com.wtn.agriculture.product.service.ProductService;
@RestController @RequestMapping("/api/products") @Tag(name="Products")
public class ProductController {
    private final ProductService service; public ProductController(ProductService service){this.service=service;}
    @GetMapping @Operation(summary="Search products with filters, sorting, and pagination")
    public ProductPageResponse search(@RequestParam(required=false) String q,@RequestParam(required=false) Long categoryId,@RequestParam(required=false) Long farmerId,@RequestParam(required=false) BigDecimal minPrice,@RequestParam(required=false) BigDecimal maxPrice,@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="20") int size,@RequestParam(defaultValue="createdAt") String sortBy,@RequestParam(defaultValue="desc") String direction){Page<ProductResponse> result=service.search(q,categoryId,farmerId,minPrice,maxPrice,page,size,sortBy,direction);return new ProductPageResponse(result.getContent(),result.getNumber(),result.getSize(),result.getTotalElements(),result.getTotalPages(),result.isFirst(),result.isLast());}
    @GetMapping("/{id}") public ProductResponse get(@PathVariable Long id){return service.get(id);}
    @PostMapping @ResponseStatus(HttpStatus.CREATED) @SecurityRequirement(name="bearerAuth")
    public ProductResponse create(@AuthenticationPrincipal Jwt jwt,@Valid @RequestBody ProductRequest request){return service.create(userId(jwt),admin(jwt),request);}
    @PutMapping("/{id}") @SecurityRequirement(name="bearerAuth")
    public ProductResponse update(@PathVariable Long id,@AuthenticationPrincipal Jwt jwt,@Valid @RequestBody ProductRequest request){return service.update(id,userId(jwt),admin(jwt),request);}
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) @SecurityRequirement(name="bearerAuth")
    public void delete(@PathVariable Long id,@AuthenticationPrincipal Jwt jwt){service.delete(id,userId(jwt),admin(jwt));}
    @PostMapping(value="/{id}/image",consumes=MediaType.MULTIPART_FORM_DATA_VALUE) @SecurityRequirement(name="bearerAuth") @Operation(summary="Upload a validated JPEG, PNG, or WebP product image")
    public ProductResponse uploadImage(@PathVariable Long id,@AuthenticationPrincipal Jwt jwt,@RequestParam("file") MultipartFile file){return service.uploadImage(id,userId(jwt),admin(jwt),file);}
    @GetMapping("/{id}/image") public ResponseEntity<ByteArrayResource> image(@PathVariable Long id){var image=service.image(id);return ResponseEntity.ok().contentType(MediaType.parseMediaType(image.mediaType())).header(HttpHeaders.CACHE_CONTROL,"private, max-age=300").body(new ByteArrayResource(image.bytes()));}
    private static Long userId(Jwt jwt){Number id=jwt.getClaim("uid");if(id==null)throw new AccessDeniedException("JWT does not contain an account identifier.");return id.longValue();}
    private static boolean admin(Jwt jwt){return jwt.getClaimAsStringList("roles").contains("ADMIN");}
    public record ProductPageResponse(java.util.List<ProductResponse> content,int number,int size,long totalElements,int totalPages,boolean first,boolean last) { }
}

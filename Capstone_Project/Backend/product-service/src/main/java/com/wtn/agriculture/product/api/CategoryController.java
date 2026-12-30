package com.wtn.agriculture.product.api;
import java.util.List;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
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
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import com.wtn.agriculture.product.service.CategoryService;
@RestController @RequestMapping("/api/categories") @Tag(name="Product categories")
public class CategoryController {
    private final CategoryService service; public CategoryController(CategoryService service){this.service=service;}
    @GetMapping public List<CategoryResponse> list(){return service.list();}
    @GetMapping("/{id}") public CategoryResponse get(@PathVariable Long id){return service.get(id);}
    @PostMapping @ResponseStatus(HttpStatus.CREATED) @SecurityRequirement(name="bearerAuth") @Operation(summary="Create category (Admin only)")
    public CategoryResponse create(@AuthenticationPrincipal Jwt jwt,@Valid @RequestBody CategoryRequest request){requireAdmin(jwt);return service.create(request);}
    @PutMapping("/{id}") @SecurityRequirement(name="bearerAuth") public CategoryResponse update(@PathVariable Long id,@AuthenticationPrincipal Jwt jwt,@Valid @RequestBody CategoryRequest request){requireAdmin(jwt);return service.update(id,request);}
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) @SecurityRequirement(name="bearerAuth") public void delete(@PathVariable Long id,@AuthenticationPrincipal Jwt jwt){requireAdmin(jwt);service.delete(id);}
    private static void requireAdmin(Jwt jwt){if(jwt==null||!jwt.getClaimAsStringList("roles").contains("ADMIN"))throw new AccessDeniedException("Admin role is required.");}
}

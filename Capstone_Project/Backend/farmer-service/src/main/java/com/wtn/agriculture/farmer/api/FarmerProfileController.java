package com.wtn.agriculture.farmer.api;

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
import com.wtn.agriculture.farmer.service.FarmerProfileService;

@RestController
@RequestMapping("/api/farmers")
@Tag(name = "Farmer profiles")
@SecurityRequirement(name = "bearerAuth")
public class FarmerProfileController {
    private final FarmerProfileService service;

    public FarmerProfileController(FarmerProfileService service) { this.service = service; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create the authenticated farmer's profile")
    public FarmerProfileResponse create(@AuthenticationPrincipal Jwt jwt, @Valid @RequestBody FarmerProfileRequest request) {
        return service.create(userId(jwt), request);
    }

    @GetMapping("/me")
    public FarmerProfileResponse mine(@AuthenticationPrincipal Jwt jwt) { return service.getMine(userId(jwt)); }

    @GetMapping
    @Operation(summary = "List farmer profiles (Admin only)")
    public List<FarmerProfileResponse> list(@AuthenticationPrincipal Jwt jwt) {
        requireAdmin(jwt);
        return service.list();
    }

    @GetMapping("/{id}")
    public FarmerProfileResponse get(@PathVariable Long id, @AuthenticationPrincipal Jwt jwt) {
        FarmerProfileResponse profile = service.get(id);
        requireOwnerOrAdmin(jwt, profile.userId());
        return profile;
    }

    @PutMapping("/{id}")
    public FarmerProfileResponse update(@PathVariable Long id, @AuthenticationPrincipal Jwt jwt,
                                        @Valid @RequestBody FarmerProfileRequest request) {
        FarmerProfileResponse current = service.get(id);
        requireOwnerOrAdmin(jwt, current.userId());
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id, @AuthenticationPrincipal Jwt jwt) {
        FarmerProfileResponse current = service.get(id);
        requireOwnerOrAdmin(jwt, current.userId());
        service.delete(id);
    }

    private static Long userId(Jwt jwt) {
        Number id = jwt.getClaim("uid");
        if (id == null) throw new AccessDeniedException("JWT does not contain an account identifier.");
        return id.longValue();
    }

    private static void requireOwnerOrAdmin(Jwt jwt, Long ownerId) {
        if (!jwt.getClaimAsStringList("roles").contains("ADMIN") && !userId(jwt).equals(ownerId)) {
            throw new AccessDeniedException("Only the profile owner or an Admin may perform this action.");
        }
    }

    private static void requireAdmin(Jwt jwt) {
        if (!jwt.getClaimAsStringList("roles").contains("ADMIN")) throw new AccessDeniedException("Admin role is required.");
    }
}

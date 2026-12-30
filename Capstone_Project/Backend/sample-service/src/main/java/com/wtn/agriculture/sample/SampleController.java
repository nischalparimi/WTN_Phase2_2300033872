package com.wtn.agriculture.sample;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Tag(name = "Foundation", description = "Endpoints used to verify service discovery and Gateway routing")
public class SampleController {
    @GetMapping("/status")
    @Operation(summary = "Return sample service status")
    public SampleStatus status() {
        return new SampleStatus("sample-service", "Service is reachable through discovery and Gateway");
    }

    public record SampleStatus(String service, String message) { }
}

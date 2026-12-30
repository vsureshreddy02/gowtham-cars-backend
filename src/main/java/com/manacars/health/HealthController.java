
package com.manacars.health;

import com.manacars.common.response.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/health")
public class HealthController {

    @GetMapping
    public ApiResponse<String> checkHealth() {

        return new ApiResponse<>(
                true,
                "Mana Cars backend is running successfully",
                "UP"
        );
    }
}

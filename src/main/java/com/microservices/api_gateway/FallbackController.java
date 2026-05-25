package com.microservices.api_gateway;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/fallback")
public class FallbackController {

    @GetMapping("/ia")
    public Map<String, Object> iaFallback() {
        return buildFallbackResponse("Service IA temporairement indisponible");
    }

    @GetMapping("/files")
    public Map<String, Object> filesFallback() {
        return buildFallbackResponse("Service Fichiers temporairement indisponible");
    }

    @GetMapping("/main")
    public Map<String, Object> mainFallback() {
        return buildFallbackResponse("Service Principal temporairement indisponible");
    }

    private Map<String, Object> buildFallbackResponse(String message) {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "SERVICE_UNAVAILABLE");
        response.put("message", message);
        response.put("timestamp", System.currentTimeMillis());
        return response;
    }
}

package com.example.urlshortener.service;

import org.springframework.stereotype.Service;
import java.net.URI;

@Service
public class EnrichmentService {

    public String extractDomain(String referer) {
        if (referer == null || referer.isBlank()) {
            return "direct";
        }
        try {
            return URI.create(referer).getHost();
        } catch (Exception e) {
            return "unknown";
        }
    }

    public String classifyDevice(String userAgent) {
        if (userAgent == null) {
            return "unknown";
        }
        String ua = userAgent.toLowerCase();
        if (ua.contains("mobile") || ua.contains("android") || ua.contains("iphone")) {
            return "Mobile";
        }
        if (ua.contains("postmanruntime") || ua.contains("curl")) {
            return "API/Tool";
        }
        return "Desktop";
    }
}

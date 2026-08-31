package com.example.urlshortener.service;

import org.springframework.stereotype.Service;

@Service
public class GeoIpService {

    public String resolveCountry(String ip) {
        if (isLocalOrPrivate(ip)) {
            return "Local/Unknown";
        }
        // Day 8+ placeholder: real deployments would call MaxMind GeoLite2 here
        return "Unknown";
    }

    private boolean isLocalOrPrivate(String ip) {
        return ip == null
                || ip.equals("0:0:0:0:0:0:0:1")
                || ip.equals("127.0.0.1")
                || ip.startsWith("192.168.")
                || ip.startsWith("10.");
    }
}

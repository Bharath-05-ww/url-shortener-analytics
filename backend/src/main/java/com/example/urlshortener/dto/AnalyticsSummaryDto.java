package com.example.urlshortener.dto;

import java.util.List;
import java.util.Map;

public class AnalyticsSummaryDto {
    private String shortCode;
    private long totalClicks;
    private List<Map<String, Object>> byCountry;
    private List<Map<String, Object>> byReferrer;
    private List<Map<String, Object>> byDevice;

    public AnalyticsSummaryDto(String shortCode, long totalClicks,
                                 List<Map<String, Object>> byCountry,
                                 List<Map<String, Object>> byReferrer,
                                 List<Map<String, Object>> byDevice) {
        this.shortCode = shortCode;
        this.totalClicks = totalClicks;
        this.byCountry = byCountry;
        this.byReferrer = byReferrer;
        this.byDevice = byDevice;
    }

    // getters
    public String getShortCode() { return shortCode; }
    public long getTotalClicks() { return totalClicks; }
    public List<Map<String, Object>> getByCountry() { return byCountry; }
    public List<Map<String, Object>> getByReferrer() { return byReferrer; }
    public List<Map<String, Object>> getByDevice() { return byDevice; }
}
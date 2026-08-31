package com.example.urlshortener.controller;

import com.example.urlshortener.dto.AnalyticsSummaryDto;
import com.example.urlshortener.service.AnalyticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/analytics")
public class AnalyticsController {

    private final AnalyticsService analyticsService;

    @Autowired
    public AnalyticsController(AnalyticsService analyticsService) {
        this.analyticsService = analyticsService;
    }

    @GetMapping("/{code}/summary")
    public AnalyticsSummaryDto summary(@PathVariable String code) {
        return analyticsService.getSummary(code);
    }

    @GetMapping("/{code}/timeseries")
    public List<Map<String, Object>> timeseries(@PathVariable String code) {
        return analyticsService.getTimeseries(code);
    }
}

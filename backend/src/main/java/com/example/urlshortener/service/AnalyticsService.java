package com.example.urlshortener.service;

import com.example.urlshortener.dto.AnalyticsSummaryDto;
import com.example.urlshortener.repository.ClickEventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class AnalyticsService {

    private final ClickEventRepository repository;

    @Autowired
    public AnalyticsService(ClickEventRepository repository) {
        this.repository = repository;
    }

    public AnalyticsSummaryDto getSummary(String shortCode) {
        long totalClicks = repository.countByShortCode(shortCode);
        List<Map<String, Object>> byCountry = toMapList(repository.countByCountry(shortCode), "country");
        List<Map<String, Object>> byReferrer = toMapList(repository.countByReferrer(shortCode), "referrer");
        List<Map<String, Object>> byDevice = toMapList(repository.countByDevice(shortCode), "device");

        return new AnalyticsSummaryDto(shortCode, totalClicks, byCountry, byReferrer, byDevice);
    }

    public List<Map<String, Object>> getTimeseries(String shortCode) {
        List<Object[]> rows = repository.countByDay(shortCode);
        List<Map<String, Object>> result = new ArrayList<>();
        for (Object[] row : rows) {
            Map<String, Object> point = new LinkedHashMap<>();
            point.put("day", row[0].toString());
            point.put("clicks", row[1]);
            result.add(point);
        }
        return result;
    }

    private List<Map<String, Object>> toMapList(List<Object[]> rows, String labelKey) {
        List<Map<String, Object>> result = new ArrayList<>();
        for (Object[] row : rows) {
            Map<String, Object> entry = new LinkedHashMap<>();
            entry.put(labelKey, row[0]);
            entry.put("count", row[1]);
            result.add(entry);
        }
        return result;
    }
}

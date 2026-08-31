package com.example.urlshortener.dto;

public class UrlListItemDto {
    private String shortCode;
    private String longUrl;
    private long totalClicks;

    public UrlListItemDto(String shortCode, String longUrl, long totalClicks) {
        this.shortCode = shortCode;
        this.longUrl = longUrl;
        this.totalClicks = totalClicks;
    }

    public String getShortCode() { return shortCode; }
    public String getLongUrl() { return longUrl; }
    public long getTotalClicks() { return totalClicks; }
}
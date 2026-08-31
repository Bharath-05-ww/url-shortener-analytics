package com.example.urlshortener.model;

import java.time.LocalDateTime;

public class ClickEvent {
    private String shortCode;
    private LocalDateTime timestamp;
    private String ip;
    private String referrer;
    private String userAgent;

    public ClickEvent() {}

    public ClickEvent(String shortCode, String ip, String referrer, String userAgent) {
        this.shortCode = shortCode;
        this.timestamp = LocalDateTime.now();
        this.ip = ip;
        this.referrer = referrer;
        this.userAgent = userAgent;
    }

    // getters and setters
    public String getShortCode() { return shortCode; }
    public void setShortCode(String shortCode) { this.shortCode = shortCode; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    public String getIp() { return ip; }
    public void setIp(String ip) { this.ip = ip; }
    public String getReferrer() { return referrer; }
    public void setReferrer(String referrer) { this.referrer = referrer; }
    public String getUserAgent() { return userAgent; }
    public void setUserAgent(String userAgent) { this.userAgent = userAgent; }
}

package com.example.urlshortener.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "click_events", indexes = {
    @Index(name = "idx_shortcode_time", columnList = "short_code, event_time")
})
public class ClickEventEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "short_code", nullable = false, length = 20)
    private String shortCode;

    @Column(name = "event_time", nullable = false)
    private LocalDateTime eventTime;

    @Column(name = "country", length = 50)
    private String country;

    @Column(name = "referrer_domain", length = 255)
    private String referrerDomain;

    @Column(name = "device", length = 20)
    private String device;

    public ClickEventEntity() {}

    public ClickEventEntity(String shortCode, LocalDateTime eventTime, String country,
                             String referrerDomain, String device) {
        this.shortCode = shortCode;
        this.eventTime = eventTime;
        this.country = country;
        this.referrerDomain = referrerDomain;
        this.device = device;
    }

   
    public Long getId() { return id; }
    public String getShortCode() { return shortCode; }
    public LocalDateTime getEventTime() { return eventTime; }
    public String getCountry() { return country; }
    public String getReferrerDomain() { return referrerDomain; }
    public String getDevice() { return device; }
}

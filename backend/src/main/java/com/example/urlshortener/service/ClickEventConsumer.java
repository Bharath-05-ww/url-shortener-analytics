package com.example.urlshortener.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.example.urlshortener.model.ClickEvent;
import com.example.urlshortener.model.ClickEventEntity;
import com.example.urlshortener.repository.ClickEventRepository;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class ClickEventConsumer {

    private final ObjectMapper objectMapper;
    private final GeoIpService geoIpService;
    private final EnrichmentService enrichmentService;
    private final ClickEventRepository clickEventRepository;

    @Autowired
    public ClickEventConsumer(GeoIpService geoIpService, EnrichmentService enrichmentService,ClickEventRepository clickEventRepository) {
        this.geoIpService = geoIpService;
        this.enrichmentService = enrichmentService;
        this.objectMapper = new ObjectMapper();
        this.clickEventRepository = clickEventRepository;
        this.objectMapper.registerModule(new com.fasterxml.jackson.datatype.jsr310.JavaTimeModule());
    }

    @KafkaListener(topics = "click-events", groupId = "analytics-service")
    public void consume(String message) {
        try {
            ClickEvent event = objectMapper.readValue(message, ClickEvent.class);

            String country = geoIpService.resolveCountry(event.getIp());
            String referrerDomain = enrichmentService.extractDomain(event.getReferrer());
            String device = enrichmentService.classifyDevice(event.getUserAgent());
            ClickEventEntity entity = new ClickEventEntity(
                    event.getShortCode(),
                    event.getTimestamp(),
                    country,
                    referrerDomain,
                    device
            );
            clickEventRepository.save(entity);

            System.out.println("ENRICHED CLICK -> code=" + event.getShortCode()
                    + " | country=" + country
                    + " | referrer=" + referrerDomain
                    + " | device=" + device
                    + " | time=" + event.getTimestamp());

        } catch (Exception e) {
            System.err.println("Failed to process click event: " + e.getMessage());
        }
    }
}

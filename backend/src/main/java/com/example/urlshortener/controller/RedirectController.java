package com.example.urlshortener.controller;

import java.net.URI;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.urlshortener.model.ClickEvent;
import com.example.urlshortener.model.UrlMapping;
import com.example.urlshortener.service.ClickEventProducer;
import com.example.urlshortener.service.UrlShortenerService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class RedirectController {

    private final ClickEventProducer clickEventProducer;

    private final UrlShortenerService service;

    @Autowired
    public RedirectController(UrlShortenerService service,ClickEventProducer clickEventProducer) {
        this.service = service;
        this.clickEventProducer = clickEventProducer;
    }

    @GetMapping("/{code}")
    public ResponseEntity<Void> redirect(@PathVariable String code,HttpServletRequest request) {
        UrlMapping mapping = service.getByShortCode(code);
        ClickEvent event = new ClickEvent(
                code,
                request.getRemoteAddr(),
                request.getHeader("Referer"),
                request.getHeader("User-Agent")
        );
        clickEventProducer.publish(event);
        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create(mapping.getLongUrl()))
                .build();
    }
}
package com.example.urlshortener.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.urlshortener.dto.UrlListItemDto;
import com.example.urlshortener.model.UrlMapping;
import com.example.urlshortener.service.UrlShortenerService;

@RestController
@RequestMapping("/api")
public class UrlController {

    private final UrlShortenerService service;

    @Autowired
    public UrlController(UrlShortenerService service) {
        this.service = service;
    }

    @PostMapping("/shorten")
    public Map<String, String> shorten(@RequestBody Map<String, String> body) {
        String longUrl = body.get("url");
        UrlMapping mapping = service.shorten(longUrl);
        return Map.of(
            "shortCode", mapping.getShortCode(),
            "shortUrl", "http://localhost:8081/" + mapping.getShortCode(),
            "longUrl", mapping.getLongUrl()
        );
    }
    
    @GetMapping("/urls")
    public List<UrlListItemDto> listAll() {
        return service.listAll();
    }
    
}

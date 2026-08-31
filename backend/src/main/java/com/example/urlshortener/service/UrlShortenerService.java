package com.example.urlshortener.service;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import com.example.urlshortener.dto.UrlListItemDto;
import com.example.urlshortener.exception.UrlNotFoundException;
import com.example.urlshortener.model.UrlMapping;
import com.example.urlshortener.repository.ClickEventRepository;
import com.example.urlshortener.repository.UrlMappingRepository;
import com.example.urlshortener.util.Base62Encoder;
import com.example.urlshortener.util.SnowflakeIdGenerator;

@Service
public class UrlShortenerService {

    private final UrlMappingRepository repository;
    private final RedisTemplate<String, String> redisTemplate;
    private final SnowflakeIdGenerator idGenerator;
    private static final String CACHE_PREFIX = "shorturl:";
    private static final long CACHE_TTL_HOURS = 24;
    private final ClickEventRepository clickEventRepository;

    @Autowired
    public UrlShortenerService(UrlMappingRepository repository,RedisTemplate<String,String> redisTemplate, SnowflakeIdGenerator idGenerator,ClickEventRepository clickEventRepository) {
        this.repository = repository;
        this.redisTemplate = redisTemplate;
        this.idGenerator = idGenerator;
        this.clickEventRepository = clickEventRepository;
    }

    public UrlMapping shorten(String longUrl) {
        // Step 1: save with shortCode still null, just to get a DB-generated id
    	 Optional<UrlMapping> existing = repository.findByLongUrl(longUrl);
    	    if (existing.isPresent()) {
    	        return existing.get();
    	    }
        UrlMapping mapping = new UrlMapping(longUrl);
        mapping.setId(idGenerator.nextId());

        // Step 2: now that we have the id, encode it and save again
        String shortCode = Base62Encoder.encode(mapping.getId());
        mapping.setShortCode(shortCode);
        return repository.save(mapping);
    }
    
    public UrlMapping getByShortCode(String shortCode) {
    	long start = System.currentTimeMillis();
    	String cacheKey = CACHE_PREFIX + shortCode;

        // 1. Check Redis first
        String cachedUrl = redisTemplate.opsForValue().get(cacheKey);
        if (cachedUrl != null) {
        	System.out.println("CACHE HIT for " + shortCode + " - " + (System.currentTimeMillis() - start) + "ms");
            UrlMapping cached = new UrlMapping(cachedUrl);
            cached.setShortCode(shortCode);
            return cached;
        }

        // 2. Cache miss - fall back to MySQL
        UrlMapping mapping = repository.findByShortCode(shortCode)
                .orElseThrow(() -> new UrlNotFoundException(shortCode));

        // 3. Populate the cache for next time
        redisTemplate.opsForValue().set(cacheKey, mapping.getLongUrl(), CACHE_TTL_HOURS, TimeUnit.HOURS);
        System.out.println("CACHE MISS for " + shortCode + " - " + (System.currentTimeMillis() - start) + "ms");
        return mapping;
    }
    
    public List<UrlListItemDto> listAll() {
        return repository.findAll().stream()
                .map(mapping -> new UrlListItemDto(
                        mapping.getShortCode(),
                        mapping.getLongUrl(),
                        clickEventRepository.countByShortCode(mapping.getShortCode())
                ))
                .collect(Collectors.toList());
    }
}

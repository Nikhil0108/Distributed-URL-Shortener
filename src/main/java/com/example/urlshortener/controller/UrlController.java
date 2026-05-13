package com.example.urlshortener.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.urlshortener.model.Url;
import com.example.urlshortener.service.UrlService;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class UrlController {

    @Autowired
    private UrlService urlService;

    // Create short URL
    @PostMapping("/shorten")
    public Url createShortUrl(@RequestBody String originalUrl) {
        return urlService.createShortUrl(originalUrl);
    }

    // Analytics
    @GetMapping("/analytics/{shortCode}")
    public Map<String, Object> getAnalytics(@PathVariable String shortCode) {
        Url url = urlService.getUrlByShortCode(shortCode);
        Map<String, Object> map = new HashMap<>();
        if (url != null) {
            map.put("originalUrl", url.getOriginalUrl());
            map.put("shortCode", url.getShortCode());
            map.put("clickCount", url.getClickCount());
        }
        return map;
    }
}
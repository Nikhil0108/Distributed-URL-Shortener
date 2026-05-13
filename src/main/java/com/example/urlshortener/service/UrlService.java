package com.example.urlshortener.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.urlshortener.model.Url;
import com.example.urlshortener.repository.UrlRepository;

import java.util.Random;

@Service
public class UrlService {

    @Autowired
    private UrlRepository urlRepository;

    // Generate 6-character short code
    public String generateShortCode() {
        String chars = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        StringBuilder code = new StringBuilder();
        Random random = new Random();

        for (int i = 0; i < 6; i++) {
            code.append(chars.charAt(random.nextInt(chars.length())));
        }

        return code.toString();
    }

    // Create and save short URL
    public Url createShortUrl(String originalUrl) {

        String shortCode = generateShortCode();

        // (Optional but good) Ensure unique code
        while (urlRepository.findByShortCode(shortCode) != null) {
            shortCode = generateShortCode();
        }

        Url url = new Url();
        url.setOriginalUrl(originalUrl);
        url.setShortCode(shortCode);
        url.setClickCount(0);

        return urlRepository.save(url);
    }

    // Find URL by short code
    public Url getUrlByShortCode(String shortCode) {
        return urlRepository.findByShortCode(shortCode);
    }

    // Save / update URL (for click count)
    public Url save(Url url) {
        return urlRepository.save(url);
    }
}
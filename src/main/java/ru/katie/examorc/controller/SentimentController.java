package ru.katie.examorc.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.Random;

@RestController
public class SentimentController {

    private final Random random = new Random();

    @GetMapping("/api/sentiment")
    public Map<String, String> getSentiment(@RequestParam String text) {
        String sentiment = analyzeSentiment(text);
        return Map.of("sentiment", sentiment);
    }

    private String analyzeSentiment(String text) {
        // Mock sentiment analysis logic
        if (text == null || text.trim().isEmpty()) {
            return "neutral";
        }
        
        // Simple mock logic based on text content
        text = text.toLowerCase();
        if (text.contains("good") || text.contains("great") || text.contains("hello") || 
            text.contains("hi") || text.contains("love") || text.contains("awesome")) {
            return "positive";
        } else if (text.contains("bad") || text.contains("terrible") || text.contains("hate") || 
                   text.contains("awful") || text.contains("worst")) {
            return "negative";
        } else {
            // Random sentiment for other cases
            String[] sentiments = {"positive", "negative", "neutral"};
            return sentiments[random.nextInt(sentiments.length)];
        }
    }
}
package com.asama.agentnetwork.controller;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.asama.agentnetwork.service.GeminiEmbeddingService;

@RestController
@RequestMapping("/api/v1/ai")
public class GeminiTestController {

	private final GeminiEmbeddingService embeddingService;

    public GeminiTestController(GeminiEmbeddingService embeddingService) {
        this.embeddingService = embeddingService;
    }

    @GetMapping("/embedding-test")
    public Map<String, Object> testEmbedding() {

        String sampleText =
                "Swiggy offers discounts on food delivery and restaurant partnerships.";

        List<Float> embedding =
                embeddingService.generateEmbedding(sampleText);

        Map<String, Object> result = new LinkedHashMap<>();

        result.put("status", "Gemini embedding generated successfully");
        result.put("model", "gemini-embedding-2");
        result.put("input", sampleText);
        result.put("dimensions", embedding.size());
        result.put("firstFiveValues",
                embedding.subList(0, Math.min(5, embedding.size())));

        return result;
    }
}

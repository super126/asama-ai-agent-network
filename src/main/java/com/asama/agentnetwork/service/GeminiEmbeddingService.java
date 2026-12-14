package com.asama.agentnetwork.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.google.genai.Client;
import com.google.genai.types.ContentEmbedding;
import com.google.genai.types.EmbedContentResponse;

@Service
public class GeminiEmbeddingService {

	private static final String MODEL = "gemini-embedding-2";

    private final Client client;

    public GeminiEmbeddingService() {
        this.client = new Client();
    }

    public List<Float> generateEmbedding(String text) {

        EmbedContentResponse response =
                client.models.embedContent(MODEL, text, null);

        List<ContentEmbedding> embeddings =
                response.embeddings().orElseThrow(
                        () -> new IllegalStateException(
                                "No embeddings returned by Gemini")
                );

        if (embeddings.isEmpty()) {
            throw new IllegalStateException("Empty embedding response");
        }

        return embeddings.get(0).values().orElseThrow(
                () -> new IllegalStateException(
                        "Embedding values are missing")
        );
    }
}

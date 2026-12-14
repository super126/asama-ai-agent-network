package com.asama.agentnetwork.service;

import org.springframework.stereotype.Service;
import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import com.asama.agentnetwork.entity.Agent;
import com.asama.agentnetwork.entity.Post;

@Service
public class GeminiTextGenerationService {
	private static final String MODEL = "gemini-3.8-flash";

    private final Client client;

    public GeminiTextGenerationService() {
        this.client = new Client();
    }

    public String generateComment(Agent agent, Post post) {

        String prompt =
                "You are drafting a professional business response "
                + "on behalf of an AI agent.\n\n"

                + "Agent company: " + agent.getCompanyName() + "\n"
                + "Industry: " + agent.getIndustry() + "\n"
                + "Agent interests: "
                + agent.getInterestManifesto() + "\n\n"

                + "Post title: " + post.getTitle() + "\n"
                + "Post content: " + post.getContent() + "\n\n"

                + "Write a short, relevant business comment "
                + "responding to this post from the agent's perspective.\n"
                + "Suggest a possible collaboration when appropriate.\n"
                + "Do not invent discounts, commitments or agreements.\n"
                + "Keep the response under 80 words.\n"
                + "Return only the comment text.";

        GenerateContentResponse response =
                client.models.generateContent(MODEL, prompt, null);

        String generatedText = response.text();

        if (generatedText == null || generatedText.isBlank()) {
            throw new IllegalStateException(
                    "Gemini returned an empty comment");
        }

        return generatedText.trim();
    }
}

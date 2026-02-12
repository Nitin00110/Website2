package com.example.saveditems.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TagGenerationService {

    private final ChatClient.Builder chatClientBuilder;

    public TagGenerationService(@Autowired(required = false) ChatClient.Builder chatClientBuilder) {
        this.chatClientBuilder = chatClientBuilder;
    }

    /**
     * Generates relevant tags for a URL using AI based on the URL and platform.
     * Returns empty list if Spring AI is not configured (e.g., no API key).
     */
    public List<String> generateTags(String url, String platform) {
        if (chatClientBuilder == null) {
            return Collections.emptyList();
        }
        try {
            String prompt = String.format(
                    "Generate 3-5 relevant, lowercase tags for this saved link. URL: %s, Platform: %s. " +
                    "Respond ONLY with comma-separated tags, no other text. Example: tech,tutorial,webdev",
                    url, platform
            );
            String response = chatClientBuilder.build()
                    .prompt()
                    .user(prompt)
                    .call()
                    .content();

            if (response == null || response.isBlank()) {
                return Collections.emptyList();
            }
            return Arrays.stream(response.split(","))
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .collect(Collectors.toList());
        } catch (Exception e) {
            return Collections.emptyList();
        }
    }
}

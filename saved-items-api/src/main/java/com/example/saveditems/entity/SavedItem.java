package com.example.saveditems.entity;

import jakarta.validation.constraints.NotBlank;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.List;

@Document(collection = "saved_items")
public class SavedItem {

    @Id
    private String id;
    @NotBlank(message = "URL is required")
    private String url;
    @NotBlank(message = "Platform is required")
    private String platform;
    private List<String> aiGeneratedTags;
    private Instant createdAt = Instant.now();

    public SavedItem() {
    }

    public SavedItem(String url, String platform, List<String> aiGeneratedTags) {
        this.url = url;
        this.platform = platform;
        this.aiGeneratedTags = aiGeneratedTags != null ? aiGeneratedTags : List.of();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public List<String> getAiGeneratedTags() {
        return aiGeneratedTags;
    }

    public void setAiGeneratedTags(List<String> aiGeneratedTags) {
        this.aiGeneratedTags = aiGeneratedTags;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
}

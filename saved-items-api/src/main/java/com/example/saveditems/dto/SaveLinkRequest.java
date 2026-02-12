package com.example.saveditems.dto;

import jakarta.validation.constraints.NotBlank;

public record SaveLinkRequest(
        @NotBlank(message = "URL is required") String url,
        @NotBlank(message = "Platform is required") String platform
) {
}

package com.ai.backend.dto;

public record TaskDto(
        Long id,
        String owner,
        String action,
        String status
) {
}

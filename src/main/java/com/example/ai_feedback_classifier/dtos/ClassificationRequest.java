package com.example.ai_feedback_classifier.dtos;

import jakarta.validation.constraints.NotBlank;

public record ClassificationRequest(@NotBlank  String message) {
}

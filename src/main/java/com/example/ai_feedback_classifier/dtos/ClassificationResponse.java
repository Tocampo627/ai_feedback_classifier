package com.example.ai_feedback_classifier.dtos;

import com.example.ai_feedback_classifier.enums.FeedbackCategory;

public record ClassificationResponse(FeedbackCategory category) {
}

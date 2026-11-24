package com.example.ai_feedback_classifier.service;

import com.example.ai_feedback_classifier.dtos.ClassificationResponse;
import com.example.ai_feedback_classifier.enums.FeedbackCategory;
import com.example.ai_feedback_classifier.integration.SpringAiFeedbackClassifier;
import org.springframework.stereotype.Service;

@Service
public class FeedbackService {

    private final SpringAiFeedbackClassifier classifier;

    public FeedbackService(SpringAiFeedbackClassifier classifier) {
        this.classifier = classifier;
    }

    public ClassificationResponse classifyThis(String userFeedback){
        String response = classifier.call(userFeedback);
        FeedbackCategory category = mapAiCategory(response);
        return new ClassificationResponse(category);
    }

    private FeedbackCategory mapAiCategory(String category){
        return switch (category) {
            case "BILLING" -> FeedbackCategory.BILLING;
            case "DELIVERY" -> FeedbackCategory.DELIVERY;
            case "PRODUCT" -> FeedbackCategory.PRODUCT;
            case "OTHER" -> FeedbackCategory.OTHER;
            default -> throw new IllegalArgumentException("Unsupported AI classification");
        };

    }
}

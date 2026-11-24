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
        // call agent to classify
        // agent responds
        // check for contains x,y,z
        // compose the return dto
        // return dto
        return new ClassificationResponse(FeedbackCategory.BILLING);
    }
}

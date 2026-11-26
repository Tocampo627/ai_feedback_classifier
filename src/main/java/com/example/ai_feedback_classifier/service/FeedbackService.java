package com.example.ai_feedback_classifier.service;

import com.example.ai_feedback_classifier.dtos.ClassificationResponse;
import com.example.ai_feedback_classifier.enums.FeedbackCategory;
import com.example.ai_feedback_classifier.exception.InvalidAiResponseException;
import com.example.ai_feedback_classifier.integration.SpringAiFeedbackClassifier;
import org.springframework.stereotype.Service;

@Service
public class FeedbackService {

    private final SpringAiFeedbackClassifier classifier;

    public FeedbackService(SpringAiFeedbackClassifier classifier) {
        this.classifier = classifier;
    }

    public ClassificationResponse classifyThis(String userFeedback){
        FeedbackCategory response = classifier.call(userFeedback);
        if (response == null) {
            throw new InvalidAiResponseException(
                    "AI returned an empty classification"
            );
        }
        return new ClassificationResponse(response);
    }

}

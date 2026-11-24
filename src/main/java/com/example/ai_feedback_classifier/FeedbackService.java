package com.example.ai_feedback_classifier;

import org.springframework.stereotype.Service;

@Service
public class FeedbackService {

    public ClassificationResponse classifyThis(String userFeedback){
        // call agent to classify
        // agent responds
        // check for contains x,y,z
        // compose the return dto
        // return dto
        return new ClassificationResponse(FeedbackCategory.BILLING);
    }
}

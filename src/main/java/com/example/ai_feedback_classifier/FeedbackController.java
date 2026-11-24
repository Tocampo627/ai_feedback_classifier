package com.example.ai_feedback_classifier;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FeedbackController {

    private final FeedbackService feedbackService;

    public FeedbackController(FeedbackService feedbackService) {
        this.feedbackService = feedbackService;
    }

    @PostMapping("/api/classify")
    public ClassificationResponse classify(@RequestBody ClassificationRequest classificationRequest) {

        return feedbackService.classifyThis(classificationRequest.message());
    }
}

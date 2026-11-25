package com.example.ai_feedback_classifier.controller;

import com.example.ai_feedback_classifier.dtos.ClassificationRequest;
import com.example.ai_feedback_classifier.dtos.ClassificationResponse;
import com.example.ai_feedback_classifier.service.FeedbackService;
import jakarta.validation.Valid;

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
    public ClassificationResponse classify(@Valid @RequestBody ClassificationRequest classificationRequest) {

        return feedbackService.classifyThis(classificationRequest.message());
    }
}

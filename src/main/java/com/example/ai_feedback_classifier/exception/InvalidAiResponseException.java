package com.example.ai_feedback_classifier.exception;

public class InvalidAiResponseException extends RuntimeException{
    public InvalidAiResponseException(String message) {
        super(message);
    }
}

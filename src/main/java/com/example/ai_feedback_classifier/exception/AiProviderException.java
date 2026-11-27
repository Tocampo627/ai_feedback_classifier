package com.example.ai_feedback_classifier.exception;

public class AiProviderException extends RuntimeException{
    public AiProviderException(String message){
        super(message);
    }
    public AiProviderException(String message, Throwable cause) {
        super(message, cause);
    }
}

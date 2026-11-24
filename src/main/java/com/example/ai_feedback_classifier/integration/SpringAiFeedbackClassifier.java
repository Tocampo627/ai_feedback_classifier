package com.example.ai_feedback_classifier.integration;

import com.example.ai_feedback_classifier.enums.FeedbackCategory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

@Component
public class SpringAiFeedbackClassifier {

    private final ChatClient chatClient;

    public SpringAiFeedbackClassifier(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public String call(String message){
        String response = chatClient.prompt()
                .system("""
                                Classify customer feedback into exactly one category:
                                BILLING, DELIVERY, PRODUCT, or OTHER.

                                Use OTHER when none of the first three categories apply.
                                Return only the category name.
                 """)
                .user(message)
                .call()
                .content();
        assert response != null;
        return response.trim().toUpperCase();
    }




}

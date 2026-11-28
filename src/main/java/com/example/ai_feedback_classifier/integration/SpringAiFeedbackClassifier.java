package com.example.ai_feedback_classifier.integration;

import com.example.ai_feedback_classifier.enums.FeedbackCategory;
import com.example.ai_feedback_classifier.exception.AiProviderException;
import com.example.ai_feedback_classifier.exception.InvalidAiResponseException;
import com.openai.errors.OpenAIException;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;
import java.util.Locale;

@Component
public class SpringAiFeedbackClassifier {

    private final ChatClient chatClient;

    public SpringAiFeedbackClassifier(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public FeedbackCategory call(String message){
        String response;

        try {
             response = chatClient.prompt()
                    .system("""
                                           Classify customer feedback into exactly one category:
                                           BILLING, DELIVERY, PRODUCT, or OTHER.
                            
                                           Use OTHER when none of the first three categories apply.
                                           Return only the category name.
                            """)
                    .user(message)
                    .call()
                    .content();
        } catch (OpenAIException ex) {
            throw new AiProviderException("AI provider request failed",ex);
        }

        if (response == null) {
            throw new InvalidAiResponseException(
                    "AI returned an empty classification"
            );
        }
        return mapAiCategory(response.trim().toUpperCase(Locale.ROOT));
    }


    private FeedbackCategory mapAiCategory(String category){
        return switch (category) {
            case "BILLING" -> FeedbackCategory.BILLING;
            case "DELIVERY" -> FeedbackCategory.DELIVERY;
            case "PRODUCT" -> FeedbackCategory.PRODUCT;
            case "OTHER" -> FeedbackCategory.OTHER;
            default -> throw new InvalidAiResponseException("Unsupported AI classification");
        };

    }



}

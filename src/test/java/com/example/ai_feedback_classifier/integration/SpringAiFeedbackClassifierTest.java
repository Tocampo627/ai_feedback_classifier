package com.example.ai_feedback_classifier.integration;

import com.example.ai_feedback_classifier.enums.FeedbackCategory;
import com.example.ai_feedback_classifier.exception.AiProviderException;
import com.example.ai_feedback_classifier.exception.InvalidAiResponseException;
import com.openai.errors.OpenAIException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.ai.chat.client.ChatClient;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class SpringAiFeedbackClassifierTest {

    private ChatClient chatClientMock;
    private SpringAiFeedbackClassifier serviceUnderTest;
    private ChatClient.CallResponseSpec callResponseMock;

    @BeforeEach
    void setUp() {
        chatClientMock = mock(ChatClient.class);
        ChatClient.Builder builderMock = mock(ChatClient.Builder.class);
        when(builderMock.build()).thenReturn(chatClientMock);
        serviceUnderTest = new SpringAiFeedbackClassifier(builderMock);

        ChatClient.ChatClientRequestSpec specMock = mock(ChatClient.ChatClientRequestSpec.class);
        when(chatClientMock.prompt()).thenReturn(specMock);
        when(specMock.system(anyString())).thenReturn(specMock);
        when(specMock.user(anyString())).thenReturn(specMock);

        callResponseMock = mock(ChatClient.CallResponseSpec.class);
        when(specMock.call()).thenReturn(callResponseMock);

    }

    @Test
    void callReturnsBillingCategoryCorrectly() {
        //GIVEN
        when(callResponseMock.content()).thenReturn("BILLING");

        //WHEN
        FeedbackCategory response = serviceUnderTest.call("I was charged twice");

        //THEN
        assertThat(response).isEqualTo(FeedbackCategory.BILLING);
    }
    @Test
    void callReturnsDeliveryCategoryCorrectly() {
        //GIVEN
        when(callResponseMock.content()).thenReturn(" Delivery");

        //WHEN
        FeedbackCategory response = serviceUnderTest.call("My package was never delivered");

        //THEN
        assertThat(response).isEqualTo(FeedbackCategory.DELIVERY);
    }
    @Test
    void callReturnsProductCategoryCorrectly() {
        //GIVEN
        when(callResponseMock.content()).thenReturn(" Product ");

        //WHEN
        FeedbackCategory response = serviceUnderTest.call("The product is great");

        //THEN
        assertThat(response).isEqualTo(FeedbackCategory.PRODUCT);
    }
    @Test
    void callReturnsOtherCategoryCorrectly() {
        //GIVEN
        when(callResponseMock.content()).thenReturn(" Other");

        //WHEN
        FeedbackCategory response = serviceUnderTest.call("The team is great");

        //THEN
        assertThat(response).isEqualTo(FeedbackCategory.OTHER);
    }

    @Test
    void shouldThrowInvalidResponseException_UnsupportedCategory() {
        when(callResponseMock.content()).thenReturn("PAYMENT_ISSUE");

        assertThatThrownBy(() -> {
            serviceUnderTest.call("I was charged twice");
        }).isInstanceOf(InvalidAiResponseException.class)
                .hasMessageContaining("Unsupported AI classification");


    }
    @Test
    void shouldThrowInvalidResponseException_nullResponse() {
        when(callResponseMock.content()).thenReturn(null);

        assertThatThrownBy(() -> {
            serviceUnderTest.call("I was charged twice");
        }).isInstanceOf(InvalidAiResponseException.class)
                .hasMessageContaining("AI returned an empty classification");

    }

    @Test
    void shouldTranslateOpenAIExceptionToAiProviderException() {
        // GIVEN
        when(callResponseMock.content())
                .thenThrow(new OpenAIException("Simulated provider failure"));

        // WHEN + THEN
        // Call serviceUnderTest.call(...)
        // Assert that AiProviderException is thrown
        // Assert that its message is "AI provider request failed"
        assertThatThrownBy(() -> {
            serviceUnderTest.call("I was charged twice");
        }).isInstanceOf(AiProviderException.class)
                .hasMessageContaining("AI provider request failed")
                .hasCauseInstanceOf(OpenAIException.class);

    }
}

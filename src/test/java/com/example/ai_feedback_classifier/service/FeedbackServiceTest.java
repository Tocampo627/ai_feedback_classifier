package com.example.ai_feedback_classifier.service;

import com.example.ai_feedback_classifier.enums.FeedbackCategory;
import com.example.ai_feedback_classifier.integration.SpringAiFeedbackClassifier;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.Mockito.*;

public class FeedbackServiceTest {

    private FeedbackService serviceUnderTest;
    private SpringAiFeedbackClassifier aiClassifierMock;

    @BeforeEach
    void setUp() {
        aiClassifierMock = mock(SpringAiFeedbackClassifier.class);
        serviceUnderTest = new FeedbackService(aiClassifierMock);
    }

    @Test
    void classifyThisDelegatesToClassifierAndReturnsCategory() {
        //GIVEN
        String feedback = "I was charged twice";
        when(aiClassifierMock.call(feedback)).thenReturn(FeedbackCategory.BILLING);

        //WHEN
       FeedbackCategory res = serviceUnderTest.classifyThis(feedback).category();

        //THEN
        verify(aiClassifierMock,times(1)).call(feedback);
        assertThat(res).isEqualTo(FeedbackCategory.BILLING);
    }


}

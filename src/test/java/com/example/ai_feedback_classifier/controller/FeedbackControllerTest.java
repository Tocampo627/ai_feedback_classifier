package com.example.ai_feedback_classifier.controller;

import com.example.ai_feedback_classifier.dtos.ClassificationResponse;
import com.example.ai_feedback_classifier.enums.FeedbackCategory;
import com.example.ai_feedback_classifier.exception.AiProviderException;
import com.example.ai_feedback_classifier.exception.GlobalExceptionHandler;
import com.example.ai_feedback_classifier.exception.InvalidAiResponseException;
import com.example.ai_feedback_classifier.service.FeedbackService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.http.MediaType;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import static org.mockito.Mockito.when;

@WebMvcTest(FeedbackController.class)
@Import(GlobalExceptionHandler.class)
public class FeedbackControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private FeedbackService feedbackService;

    @Test
    void shouldReturnBillingForValidRequest() throws Exception {
        //GIVEN
        when(feedbackService.classifyThis("I was charged twice"))
                .thenReturn(new ClassificationResponse(FeedbackCategory.BILLING));
        //WHEN

        //THEN
        mockMvc.perform(post("/api/classify")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"message\":\"I was charged twice\"}"))
                .andExpect(jsonPath("$.category").value("BILLING"))
                .andExpect(status().isOk());
    }
    @Test
    void shouldRejectMissingRequestBody() throws Exception {
        mockMvc.perform(post("/api/classify")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.title").value("Invalid Request"))
                .andExpect(jsonPath("$.detail")
                        .value("Request body is missing or malformed"));

        verifyNoInteractions(feedbackService);
    }
    @Test
    void shouldRejectBlankMessage() throws Exception {
        mockMvc.perform(post("/api/classify")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"message\":\" \"}")
                )
                .andExpect(status().isBadRequest())

                .andExpect(jsonPath("$.title").value("Invalid Request"))
                .andExpect(jsonPath("$.detail")
                        .value("Request body is not valid or is malformed"));

        verifyNoInteractions(feedbackService);
    }
    @Test
    void shouldRejectMissingMessage() throws Exception {
        mockMvc.perform(post("/api/classify")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}")
                )
                .andExpect(status().isBadRequest())

                .andExpect(jsonPath("$.title").value("Invalid Request"))
                .andExpect(jsonPath("$.detail")
                        .value("Request body is not valid or is malformed"));

        verifyNoInteractions(feedbackService);
    }
    @Test
    void shouldRejectMalformedMessage() throws Exception {
        mockMvc.perform(post("/api/classify")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"message\":}")
                )
                .andExpect(status().isBadRequest())

                .andExpect(jsonPath("$.title").value("Invalid Request"))
                .andExpect(jsonPath("$.detail")
                        .value("Request body is missing or malformed"));

        verifyNoInteractions(feedbackService);
    }
    @Test
    void shouldReturnBadGatewayForProviderFailure() throws Exception {
        //GIVEN
        when(feedbackService.classifyThis(anyString()))
                .thenThrow(new AiProviderException("Provider failure"));
        //WHEN

        //THEN
        mockMvc.perform(post("/api/classify")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"message\":\"I was charged twice\"}"))
                .andExpect(status().isBadGateway())
                .andExpect(jsonPath("$.title").value("AI Provider Unavailable"))
                .andExpect(jsonPath("$.status").value(502));
    }

    @Test
    void shouldReturnBadGatewayForInvalidAiResponse() throws Exception {
        //GIVEN
        when(feedbackService.classifyThis(anyString()))
                .thenThrow(new InvalidAiResponseException(
                        "Unsupported AI classification"
                ));
        //WHEN

        //THEN
        mockMvc.perform(post("/api/classify")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"message\":\"I was charged twice\"}"))
                .andExpect(status().isBadGateway())
                .andExpect(status().isBadGateway())
                .andExpect(jsonPath("$.title").value("Invalid Upstream Service Response"));
    }

}

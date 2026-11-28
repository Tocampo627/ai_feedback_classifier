package com.example.ai_feedback_classifier.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ProblemDetail handleHttpMessageNotReadableException(HttpMessageNotReadableException ex) {
        ProblemDetail problem = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
        problem.setTitle("Invalid Request");
        problem.setDetail("Request body is missing or malformed");
        problem.setStatus(HttpStatus.BAD_REQUEST);
        return problem;
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleValidationException(MethodArgumentNotValidException ex) {
        // 1. Create a ProblemDetail with HTTP
        ProblemDetail problem = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
        // 2. Set a descriptive title
        problem.setTitle("Invalid Request");
        // 3. Set a safe, understandable detail
        problem.setDetail("Request body is not valid or is malformed");
        // 4. Return the ProblemDetail
        return problem;
    }

    @ExceptionHandler(InvalidAiResponseException.class)
    public ProblemDetail handleInvalidAiResponseException(InvalidAiResponseException ex) {
        // 1. Create a ProblemDetail with HTTP
        ProblemDetail problem = ProblemDetail.forStatus(HttpStatus.BAD_GATEWAY);
        // 2. Set a descriptive title
        problem.setTitle("Invalid Upstream Service Response");
        // 3. Set a safe, understandable detail
        problem.setDetail("An invalid response from an upstream service");
        // 4. Return the ProblemDetail
        return problem;
    }

    @ExceptionHandler(AiProviderException.class)
    public ProblemDetail handleAiProviderException(AiProviderException ex) {
        // 1. Create a ProblemDetail with HTTP
        ProblemDetail problem = ProblemDetail.forStatus(HttpStatus.BAD_GATEWAY);
        problem.setStatus(502);
        // 2. Set a descriptive title
        problem.setTitle("AI Provider Unavailable");
        // 3. Set a safe, understandable detail
        problem.setDetail("Classification Service is Currently Unavailable");
        // 4. Return the ProblemDetail
        return problem;
    }

}

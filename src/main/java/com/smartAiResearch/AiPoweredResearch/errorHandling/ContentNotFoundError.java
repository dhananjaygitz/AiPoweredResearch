package com.smartAiResearch.AiPoweredResearch.errorHandling;

public class ContentNotFoundError extends RuntimeException {

    public ContentNotFoundError(String message) {
        super(message);
    }
}

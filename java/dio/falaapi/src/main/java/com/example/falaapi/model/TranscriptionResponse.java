package com.example.falaapi.model;

public record TranscriptionResponse(
        String fileName,
        String model,
        String text
) {}

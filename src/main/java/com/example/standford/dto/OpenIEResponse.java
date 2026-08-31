package com.example.standford.dto;

public record OpenIEResponse(
        String subject,
        String relation,
        String object,
        double confidence
) {
}
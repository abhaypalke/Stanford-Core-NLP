package com.example.standford.dto;

public record ParseTreeResponse(
        String sentence,
        String parseTree
) {
}
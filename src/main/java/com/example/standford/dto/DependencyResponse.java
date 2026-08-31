package com.example.standford.dto;

public record DependencyResponse(
        String governor,
        String relation,
        String dependent
) {
}
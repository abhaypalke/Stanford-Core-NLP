package com.example.standford.dto;

public record AnnotationResponse(

        String token,
        String pos,
        String lemma,
        String ner

) {
}
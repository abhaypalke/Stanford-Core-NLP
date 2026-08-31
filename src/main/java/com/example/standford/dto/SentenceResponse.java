package com.example.standford.dto;

import java.util.List;

public record SentenceResponse(
		 String sentence,
	     List<TokenResponse> tokens
	        ) {}

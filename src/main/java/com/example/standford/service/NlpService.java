package com.example.standford.service;

import java.util.List;

import com.example.standford.dto.AnnotationResponse;
import com.example.standford.dto.CoreferenceResponse;
import com.example.standford.dto.DependencyResponse;
import com.example.standford.dto.EntityResponse;
import com.example.standford.dto.LemmaResponse;
import com.example.standford.dto.OpenIEResponse;
import com.example.standford.dto.ParseTreeResponse;
import com.example.standford.dto.PosResponse;
import com.example.standford.dto.SentenceResponse;
import com.example.standford.dto.SentimentResponse;

public interface NlpService {

	List<SentenceResponse> tokenize(String text);

	List<PosResponse> posTag(String text);

	List<LemmaResponse> lemmatize(String text);

	List<EntityResponse> extractEntities(String text);
	
	List<DependencyResponse> dependencies(String text);
	
	List<ParseTreeResponse> parseTree(String text);
	
	List<CoreferenceResponse> resolveCoreference(String text);
	
	List<SentimentResponse> analyzeSentiment(String text);
	
	List<OpenIEResponse> extractFacts(String text);
	
	List<AnnotationResponse> annotation(String text);

}

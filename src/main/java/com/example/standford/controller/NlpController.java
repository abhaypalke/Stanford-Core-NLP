package com.example.standford.controller;

import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
import com.example.standford.service.NlpService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/nlp")
@RequiredArgsConstructor
public class NlpController {

	private final NlpService nlpService;
	
	@PostMapping("/tokenize")
	public List<SentenceResponse> tokenize(@RequestBody String text) {
		
		return nlpService.tokenize(text);
	}
	
	@PostMapping("/posTag")
	public List<PosResponse> posTag(@RequestBody String text) {
		return nlpService.posTag(text);
	}
	
	@PostMapping("/lemma")
	public List<LemmaResponse> lemmatize(@RequestBody String text) {
		return nlpService.lemmatize(text);
	}
	
	@PostMapping("/entities")
	public List<EntityResponse> extractEntities(@RequestBody String text) {
		return nlpService.extractEntities(text);
	}
	
	@PostMapping("/dependencies")
    public List<DependencyResponse> dependencies(
            @RequestBody String text
    ) {
        return nlpService.dependencies(text);
    }
	
	@PostMapping("/parse-tree")
    public List<ParseTreeResponse> parseTree(
            @RequestBody String text
    ) {
        return nlpService.parseTree(text);
    }
	
	@PostMapping("/coreference")
    public List<CoreferenceResponse> resolve(
            @RequestBody String text
    ) {
        return nlpService.resolveCoreference(text);
    }
	
	@PostMapping("/sentiment")
    public List<SentimentResponse> sentiment(
            @RequestBody String text
    ) {
        return nlpService.analyzeSentiment(text);
    }
	
	@PostMapping("/openie")
    public List<OpenIEResponse> openIE(
            @RequestBody String text
    ) {
        return nlpService.extractFacts(text);
    }
	
	@PostMapping("/annotation")
    public List<AnnotationResponse> annotation(
            @RequestBody String text
    ) {
        return nlpService.annotation(text);
    }
}






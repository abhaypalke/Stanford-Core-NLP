package com.example.standford.serviceImpl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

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
import com.example.standford.dto.TokenResponse;
import com.example.standford.service.NlpService;

import edu.stanford.nlp.coref.data.CorefChain;
import edu.stanford.nlp.ie.util.RelationTriple;
import edu.stanford.nlp.ling.CoreAnnotations;
import edu.stanford.nlp.ling.CoreLabel;
import edu.stanford.nlp.naturalli.NaturalLogicAnnotations;
import edu.stanford.nlp.pipeline.CoreDocument;
import edu.stanford.nlp.pipeline.CoreEntityMention;
import edu.stanford.nlp.pipeline.CoreSentence;
import edu.stanford.nlp.pipeline.StanfordCoreNLP;
import edu.stanford.nlp.semgraph.SemanticGraphEdge;
import edu.stanford.nlp.trees.Tree;
import edu.stanford.nlp.util.CoreMap;
import lombok.RequiredArgsConstructor;
import edu.stanford.nlp.pipeline.Annotation;


@Service
@RequiredArgsConstructor
public class NlpServiceImpl implements NlpService {
	
	private final StanfordCoreNLP pipeline;

	@Override
	public List<SentenceResponse> tokenize(String text) {
		
		CoreDocument document = new CoreDocument(text);
		
		pipeline.annotate(document);
		
		List<SentenceResponse> response = new ArrayList<>();
		
		for (CoreSentence sentence : document.sentences()) {
			List<TokenResponse> tokens = new ArrayList<>();
			
			for(CoreLabel token :sentence.tokens()) {
				tokens.add(
						new TokenResponse(
								token.word())
						);
			}
			response.add(
					new SentenceResponse(
							sentence.text(), 
							tokens));
		}
		
		return response;		
	}

	@Override
	public List<PosResponse> posTag(String text) {
		
		CoreDocument document = new CoreDocument(text);
		
		pipeline.annotate(document);
		
		List<PosResponse> response = new ArrayList<>();
		
		for(CoreLabel token : document.tokens()) {
			response.add(
					new PosResponse(
							token.word(), 
							token.tag()));
		}
		return response;
	}

	@Override
	public List<LemmaResponse> lemmatize(String text) {
		
		CoreDocument document = new CoreDocument(text);
		
		pipeline.annotate(document);
		
		List<LemmaResponse> response = new ArrayList<>();
		
		for(CoreLabel token : document.tokens()) {
			response.add(
					new LemmaResponse(
							token.word(), 
							token.tag(),
							token.lemma()
							)
					);
		}
		
		return response;
	}

	@Override
	public List<EntityResponse> extractEntities(String text) {
		
		CoreDocument document = new CoreDocument(text);
		
		pipeline.annotate(document);
		
		List<EntityResponse> response = new ArrayList<>();
		
		for(CoreEntityMention entity : document.entityMentions()) {
			response.add(
					new EntityResponse(
							entity.text(), 
							entity.entityType()
							)
					);
		}
		
		return response;
	}
	
	@Override
    public List<DependencyResponse> dependencies(String text) {

        CoreDocument document = new CoreDocument(text);

        pipeline.annotate(document);

        List<DependencyResponse> response = new ArrayList<>();

        for (CoreSentence sentence : document.sentences()) {

            for (SemanticGraphEdge edge :
                    sentence.dependencyParse().edgeIterable()) {

                response.add(
                        new DependencyResponse(
                                edge.getGovernor().word(),
                                edge.getRelation().toString(),
                                edge.getDependent().word()
                        )
                );
            }
        }

        return response;
    }
	
	@Override
    public List<ParseTreeResponse> parseTree(String text) {

        CoreDocument document = new CoreDocument(text);

        pipeline.annotate(document);

        List<ParseTreeResponse> response = new ArrayList<>();

        for (CoreSentence sentence : document.sentences()) {

            Tree tree = sentence.constituencyParse();

            response.add(
                    new ParseTreeResponse(
                            sentence.text(),
                            tree.pennString()
                    )
            );
        }

        return response;
    }
	
	 @Override
	    public List<CoreferenceResponse> resolveCoreference(String text) {

	        CoreDocument document = new CoreDocument(text);

	        pipeline.annotate(document);

	        List<CoreferenceResponse> response = new ArrayList<>();

	        Map<Integer, CorefChain> chains = document.corefChains();

	        for (CorefChain chain : chains.values()) {

	            String representative =
	                    chain.getRepresentativeMention().mentionSpan;

	            for (CorefChain.CorefMention mention :
	                    chain.getMentionsInTextualOrder()) {

	                response.add(
	                        new CoreferenceResponse(
	                                representative,
	                                mention.mentionSpan
	                        )
	                );
	            }
	        }

	        return response;
	    }
	 
	 @Override
	    public List<SentimentResponse> analyzeSentiment(String text) {

	        CoreDocument document = new CoreDocument(text);

	        pipeline.annotate(document);

	        List<SentimentResponse> response = new ArrayList<>();
	        for (CoreSentence sentence : document.sentences()) {

	            response.add(
	                    new SentimentResponse(
	                            sentence.text(),
	                            sentence.sentiment()
	                    )
	            );
	        }

	        return response;
	    }
	 
//	 @Override
//	    public List<OpenIEResponse> extractFacts(String text) {
//
//	        CoreDocument document = new CoreDocument(text);
//
//	        pipeline.annotate(document);
//
//	        List<OpenIEResponse> response = new ArrayList<>();
//
//	        for (CoreSentence sentence : document.sentences()) {
//
//	            Collection<RelationTriple> triples =
//	                    sentence.relationTriples();
//	            
//	            for (RelationTriple triple : triples) {
//
//	                response.add(
//	                        new OpenIEResponse(
//	                                triple.subjectGloss(),
//	                                triple.relationGloss(),
//	                                triple.objectGloss(),
//	                                triple.confidence
//	                        )
//	                );
//	            }
//	        }
//	        return response;
//	    }
	 
	 @Override
	 public List<OpenIEResponse> extractFacts(String text) {

	     CoreDocument document = new CoreDocument(text);
	     pipeline.annotate(document);

	     List<OpenIEResponse> response = new ArrayList<>();

	     for (CoreSentence sentence : document.sentences()) {

	         Collection<RelationTriple> triples =
	                 sentence.coreMap().get(NaturalLogicAnnotations.RelationTriplesAnnotation.class);

	         if (triples == null) {
	             continue;
	         }

	         for (RelationTriple triple : triples) {
	             response.add(
	                 new OpenIEResponse(
	                     triple.subjectGloss(),
	                     triple.relationGloss(),
	                     triple.objectGloss(),
	                     triple.confidence
	                 )
	             );
	         }
	     }

	     return response;
	 }
	 
	 @Override
	    public List<AnnotationResponse> annotation(String text) {

	        Annotation annotation = new Annotation(text);

	        pipeline.annotate(annotation);

	        List<AnnotationResponse> response = new ArrayList<>();

	        List<CoreMap> sentences =
	                annotation.get(
	                        CoreAnnotations.SentencesAnnotation.class
	                );

	        for (CoreMap sentence : sentences) {

	            List<CoreLabel> tokens =
	                    sentence.get(
	                            CoreAnnotations.TokensAnnotation.class
	                    );

	            for (CoreLabel token : tokens) {

	                response.add(

	                        new AnnotationResponse(

	                                token.get(
	                                        CoreAnnotations.TextAnnotation.class
	                                ),

	                                token.get(
	                                        CoreAnnotations.PartOfSpeechAnnotation.class
	                                ),

	                                token.get(
	                                        CoreAnnotations.LemmaAnnotation.class
	                                ),

	                                token.get(
	                                        CoreAnnotations.NamedEntityTagAnnotation.class
	                                )

	                        )
	                );
	            }
	        }

	        return response;
	    }
	 
}












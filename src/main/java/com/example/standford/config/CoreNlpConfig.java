package com.example.standford.config;

import edu.stanford.nlp.pipeline.StanfordCoreNLP;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Properties;

@Configuration
public class CoreNlpConfig {
	
	@Bean
	public StanfordCoreNLP stanfordCoreNLP() {
		
		Properties properties = new Properties();
		
		properties.setProperty(
			    "annotators",
			    "tokenize,ssplit,pos,lemma,ner,parse,depparse,coref,sentiment,natlog,openie"
			);
		
		properties.setProperty("ner.useSUTime", "false");
		
		return new StanfordCoreNLP(properties);
	}

}

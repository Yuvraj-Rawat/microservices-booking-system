package com.example.demo.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class Appconfiguration {

	@Bean
	public WebClient webclientconfiguration() {
		
		return WebClient.builder().build();
	}
	
}

// builder bind data and build make it in single.

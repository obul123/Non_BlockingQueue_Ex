package com.example.ThirdApplication.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class SwaggerConfig {

	@Bean
	public OpenAPI openAPI(@Value("${swagger-name}") String appname) {
		return new OpenAPI().info(new Info().title(appname).description("My Application")
				.termsOfService("start.spring.io").version("7.8.9"));
	}

}

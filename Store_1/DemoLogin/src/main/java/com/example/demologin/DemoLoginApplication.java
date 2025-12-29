package com.example.demologin;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication // Annotation quan trọng nhất của Spring Boot
@ConfigurationPropertiesScan // Kích hoạt @ConfigurationProperties
public class DemoLoginApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoLoginApplication.class, args);
	}
}

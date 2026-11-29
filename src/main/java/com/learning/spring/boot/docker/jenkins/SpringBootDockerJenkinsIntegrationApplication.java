package com.learning.spring.boot.docker.jenkins;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class SpringBootDockerJenkinsIntegrationApplication {
	
	@GetMapping("/jenkins")
    public String getMessage() {
    	return "Spring Boot jenkins docker images";
    }
	public static void main(String[] args) {
		SpringApplication.run(SpringBootDockerJenkinsIntegrationApplication.class, args);
	}

}

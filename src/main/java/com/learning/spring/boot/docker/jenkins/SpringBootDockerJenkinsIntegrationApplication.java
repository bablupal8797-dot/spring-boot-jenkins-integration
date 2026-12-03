package com.learning.spring.boot.docker.jenkins;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class SpringBootDockerJenkinsIntegrationApplication {
	@Autowired
	Tesing test;
	@GetMapping("/jenkins")
    public String getMessage() {
		String test1=test.getMessage();
    	return "Spring Boot jenkins docker images --> "+test1;
    }
	public static void main(String[] args) {
		SpringApplication.run(SpringBootDockerJenkinsIntegrationApplication.class, args);
	}

}

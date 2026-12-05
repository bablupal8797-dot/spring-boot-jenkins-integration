package com.learning.spring.boot.docker.jenkins;

import org.springframework.stereotype.Component;

@Component
public class Tesing {
public String getMessage() {
	System.out.println("Testing...");
	System.out.println("uuuu");
	
	return "called123456";
}
}

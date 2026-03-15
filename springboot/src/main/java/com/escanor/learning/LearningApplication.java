package com.escanor.learning;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class LearningApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(LearningApplication.class, args);
		Dev obj = context.getBean(Dev.class);
		obj.now_show();
	}

}

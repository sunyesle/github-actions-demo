package com.sunyesle.github_actions_demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.TimeZone;

@SpringBootApplication
public class GithubActionsDemoApplication {

	public static void main(String[] args) {
		TimeZone.setDefault(TimeZone.getTimeZone("GMT+09:00"));
		SpringApplication.run(GithubActionsDemoApplication.class, args);
	}

}

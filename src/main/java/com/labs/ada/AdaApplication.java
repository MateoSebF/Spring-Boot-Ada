package com.labs.ada;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.github.cdimascio.dotenv.Dotenv;
import io.github.cdimascio.dotenv.DotenvException;

@SpringBootApplication
public class AdaApplication {

	public static void main(String[] args) {
		// Load environment variables from .env file if it exists
		try {
			Dotenv dotenv = Dotenv.configure().ignoreIfMissing().load();
			// Set system properties from .env file
			dotenv.entries().forEach(e -> System.setProperty(e.getKey(), e.getValue()));
		} catch (DotenvException e) {
			// Continue without .env file
		}

		SpringApplication.run(AdaApplication.class, args);
	}

}

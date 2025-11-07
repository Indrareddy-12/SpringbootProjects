package com.example.OcrProject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class OcrProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(OcrProjectApplication.class, args);
	}

}

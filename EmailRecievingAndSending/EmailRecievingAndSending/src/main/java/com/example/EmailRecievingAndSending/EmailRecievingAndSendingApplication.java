package com.example.EmailRecievingAndSending;

import com.example.EmailRecievingAndSending.Service.EmailReadingService;
import com.example.EmailRecievingAndSending.Service.EmailReceivingPractice;
import com.example.EmailRecievingAndSending.Service.EmailReceivingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class EmailRecievingAndSendingApplication implements CommandLineRunner  {
@Autowired
EmailReadingService service;

    @Autowired
    private EmailReceivingService emailReceivingService;
	public static void main(String[] args) {
		SpringApplication.run(EmailRecievingAndSendingApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
      //  service.getFolders();
    }
}

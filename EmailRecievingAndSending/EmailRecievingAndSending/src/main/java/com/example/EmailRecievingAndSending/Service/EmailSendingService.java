package com.example.EmailRecievingAndSending.Service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.FileSystemResource;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.thymeleaf.Thymeleaf;
import org.thymeleaf.context.Context;

import java.util.HashMap;
import java.util.Objects;

@Service

public class EmailSendingService {

    @Autowired
    private JavaMailSender mailSender;

//    private final Thymeleaf thymeleaf;

//    public EmailSendingService(JavaMailSender mailSender, Thymeleaf thymeleaf) {
//        this.mailSender = mailSender;
//        this.thymeleaf = thymeleaf;
//    }

    @Value("${spring.mail.username}")
    private String from;


    public void sendMail(String to, String body, String subject) {

        SimpleMailMessage mailMessage = new SimpleMailMessage();
        mailMessage.setFrom(from);
        mailMessage.setTo(to);
        mailMessage.setSubject(subject);
        mailMessage.setText(body);

        mailSender.send(mailMessage);

    }

    @Async("threadTask")
    public void sendMailWithAttachment(String to, String html, String subject, MultipartFile file, HashMap<String, Object> model) {


        try {
            MimeMessage message = mailSender.createMimeMessage();

            MimeMessageHelper helper = new MimeMessageHelper(message, true);
            helper.setSubject(subject);
            helper.setTo(to);

            helper.addAttachment(file.getOriginalFilename(), file);

            String htmlBody = "<h1>Welcome to our Application!</h1>" +
                    "<p>Here is our company logo:</p>" +
                    "<strong><img src='cid:inline' /></strong>" +
                    "<p>Best regards, The Team</p>";
            helper.setText(htmlBody, true);
            ClassPathResource resource = new ClassPathResource("Google__G__logo.svg.png");
            helper.addInline("inline", resource);

            mailSender.send(message);

            Context context = new Context();


        } catch (MessagingException e) {
            throw new RuntimeException(e);
        }
    }

    public void sendMailWithInline(String to){



        try {
            MimeMessage message=mailSender.createMimeMessage();

            MimeMessageHelper helper=new MimeMessageHelper(message,true);

            helper.setTo(to);


            String htmlBody="<h1>Welcome to our Application!</h1>" +
                    "<p>Here is our company logo:</p>" +
                    "<strong><img src='cid:inline' /></strong>" +
                    "<p>Best regards, The Team</p>";
            helper.setText(htmlBody,true);
ClassPathResource resource=new ClassPathResource("Email/Google__G__logo.svg.png");
            helper.addInline("inline",resource);

            mailSender.send(message);


        } catch (MessagingException e) {
            throw new RuntimeException(e);
        }


    }




}

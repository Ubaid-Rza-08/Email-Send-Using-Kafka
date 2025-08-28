package com.demo.consumer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender eMailSender;

//    @Value("${spring.mail.properties.domain}")
//    private String domain;

    public String sendEmail(Email email) {

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(email.getTo());
        message.setSubject(email.getSubject());
        message.setText(email.getBody());
        message.setFrom("rzamoubaid@gmail.com");
        eMailSender.send(message);
        return "Email sent successfully!";
//scm@demomailtrap.co
    }
}

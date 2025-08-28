package com.demo.consumer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaConsumer {

    @Autowired
    private final EmailService emailService;

    public KafkaConsumer(EmailService emailService) {
        this.emailService = emailService;
    }

//    @KafkaListener(topics = "my-topic", groupId = "my-new-group")
//    public void listen1(String message) {
//        System.out.println("Received Message 1: " + message);
//    }
//
//    @KafkaListener(topics = "my-topic", groupId = "my-new-group")
//    public void listen2(String message) {
//        System.out.println("Received Message 2: " + message);
//    }
//
//    @KafkaListener(topics = "my-topic-new", groupId = "my-new-group-rider")
//    public void listenRiderLocation(RiderLocation location) {
//        System.out.println("Received Location: " + location.getRiderId()
//                + " : " + location.getLatitude() + " : " + location.getLongitude());
//    }

    @KafkaListener(topics = "my-topic-new", groupId = "my-new-group-rider")
    public void listenRiderLocation(Email email) {
        emailService.sendEmail(email);
        System.out.println("Received email: " + email.getTo()
                + " : " + email.getSubject() + " : " + email.getBody());
    }

    @KafkaListener(topics = "myy-topic", groupId = "my-new-group")
    public void listen1(String message) {
        System.out.println("Received Message1: " + message);
    }

    @KafkaListener(topics = "myy-topic", groupId = "my-new-group")
    public void listen2(String message) {
        System.out.println("Received Message2: " + message);
    }
}

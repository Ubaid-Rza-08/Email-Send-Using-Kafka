package com.demo.producer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api")
public class KafkaProducer {

    private final KafkaTemplate<String, Email> kafkaTemplate;

    public KafkaProducer(KafkaTemplate<String, Email> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }
//
    @PostMapping("/send")
    public String sendMessage(@RequestBody Email email) {

        kafkaTemplate.send("my-topic-new", email);
        return "Message sent: " + email.getTo();
    }

//    private final KafkaTemplate<String,String> kafkaTemplate;
//
//    public KafkaProducer(KafkaTemplate<String, String> kafkaTemplate) {
//        this.kafkaTemplate = kafkaTemplate;
//    }
//    @PostMapping("/send")
//    public String sendMessage(@RequestParam String message){
//        kafkaTemplate.send("my-topic-new", message);
//        return "Message send: " + message;
//    }
}

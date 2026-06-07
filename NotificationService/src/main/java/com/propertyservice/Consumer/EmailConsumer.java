package com.propertyservice.Consumer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

import com.propertyservice.dto.EmailRequest;

public class EmailConsumer {
	@Autowired
	private JavaMailSender mailSender;
	@Autowired
	private EmailRequest emailRequest;
	
	
	@KafkaListener(topics ="email-send",groupId="notification-group")
	public void consume(EmailConsumer request) {
		
		SimpleMailMessage message = new SimpleMailMessage();
		message.setTo(emailRequest.getTo());
		message.setSubject(emailRequest.getSubject());
		message.setText(emailRequest.getBody());
		
		mailSender.send(message);
		
	
		
		
	}
	
}

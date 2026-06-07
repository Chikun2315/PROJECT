package com.propertyservice.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.propertyservice.Constants.AppConstants;
import com.propertyservice.dto.EmailRequest;

@Service
public class EmailRequestListner {
	@Autowired
	private JavaMailSender javaMailSender; 

	@KafkaListener(topics = AppConstants.TOPIC, groupId="group_email")
	public void kafakSubscriberContent(String emailRequest) {
//		System.out.print("_____________ Msg fecthed From Kafka_________________");
//		System.out.println(emailRequest);
		ObjectMapper mapper = new ObjectMapper();
		try {
			
			EmailRequest emailContent = mapper.readValue(emailRequest, EmailRequest.class);
			System.out.println(emailContent.getTo());
			System.out.println(emailContent.getSubject());
			System.out.println(emailContent.getBody());
			
			// mail sender code 
			SimpleMailMessage message = new SimpleMailMessage();
			message.setTo(emailContent.getTo());
			message.setSubject(emailContent.getSubject());
			message.setText(emailContent.getBody());
			
			javaMailSender.send(message);
			
			
			
		} catch (JsonProcessingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	
}

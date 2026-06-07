package com.propertyservice.Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.ObjectMetadata;

@Service
public class s3Service {
	@Autowired
	private AmazonS3 amazons3;
	
	@Value("${aws.s3.bucket.name}")
	private String bucketName;
	
	
	public List<String> uploadFiles(MultipartFile[] files){
		
		List<String> urls = new ArrayList<>();
		
		
		for(MultipartFile file:files) {
			String fileName = UUID.randomUUID().toString()+"_"+file.getOriginalFilename();
			
			try {
				
				ObjectMetadata metadata = new ObjectMetadata();
				
				metadata.setContentLength(file.getSize());
				amazons3.putObject(bucketName, fileName, file.getInputStream(), metadata);
				String url = amazons3.getUrl(bucketName, fileName).toString();
				urls.add(url);
				
			}catch(IOException e) {
				
				throw new RuntimeException("Error uploading a file to s3", e);
			}
			
			
			return urls;
			
			
			
		}
		
		
		
		
		return null;
	}
	
	
	
	
}

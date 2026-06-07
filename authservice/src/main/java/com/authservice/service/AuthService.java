package com.authservice.service;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.authservice.dto.APIResponse;import com.authservice.dto.UserDto;
import com.authservice.entity.User;
import com.authservice.repository.UserRepository;

@Service
public class AuthService {
	
@Autowired	
private UserRepository userRepository;

@Autowired	
private PasswordEncoder passwordEncoder;


APIResponse<String> response = new APIResponse<>();
	
//check if the user name is present or not

	public APIResponse<String> register(UserDto userDto){
	
	
		if(userRepository.existsByUsername(userDto.getUsername())) {
		response.setMessage("Registration failed");
		response.setStatusCode(409);
		response.setData("User name alredy exist");
		return response;
		}
		
	
	
	//check if the email is present or not
			if(userRepository.existsByEmail(userDto.getEmail())) {
			response.setMessage("Registration afailed");
			response.setStatusCode(409);
			response.setData("Email already exists");
			return response;
			}
	
	//save the user with encrypted password in db
	
		String encryptedPassword = passwordEncoder.encode(userDto.getPassword());
		User user = new User();
		BeanUtils.copyProperties(userDto, user);
		user.setPassword(encryptedPassword);
		user.setRole("ROLE_ADMIN");
		
		User savedUser = userRepository.save(user);
		if(savedUser==null) {
			//custom exceptions
		}
		
		
		
		//return the response to the user with API Response 
		
		response.setMessage("Registration Completed");
		response.setStatusCode(201);
		response.setData("User created suceffully");
		return response;
	
	
	
	
	
	
}


 



















	
	

}

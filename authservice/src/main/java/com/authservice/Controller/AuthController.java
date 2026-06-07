package com.authservice.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.authservice.dto.APIResponse;
import com.authservice.dto.LoginDto;
import com.authservice.dto.UserDto;
import com.authservice.service.AuthService;
import com.authservice.service.JWTService;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
	
	@Autowired
	private AuthService authservice;
	
	@Autowired
	private AuthenticationManager authenticationManager;
	
	@Autowired
	private JWTService jwtService;
	
	
	

	
	@PostMapping("/register")
	public ResponseEntity<APIResponse<String>> register(
			@RequestBody UserDto userDto
			){
		APIResponse<String> response = authservice.register(userDto);
		return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getStatusCode())); 
		
	}
	
	
	@PostMapping("/login")
	public ResponseEntity<APIResponse<String>> login(@RequestBody LoginDto loginDto){
		
		APIResponse<String> response = new APIResponse<>();
		
		UsernamePasswordAuthenticationToken tocken = new UsernamePasswordAuthenticationToken(loginDto.getUsername(), loginDto.getPassword());
		try {
			Authentication authenticate = authenticationManager.authenticate(tocken);
			if(authenticate.isAuthenticated()) {
				String jwtToken = jwtService.generateJWTToken(loginDto.getUsername(), authenticate.getAuthorities().iterator().next().getAuthority());
				response.setMessage("Login sucessful");
				response.setStatusCode(201);
				response.setData(jwtToken);
				return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getStatusCode()));
				
			}
			
			
		} catch(Exception e) {
			e.printStackTrace();
		}
		response.setData("failed");
		response.setStatusCode(401);
		response.setMessage("Access Denied");
		return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getStatusCode()));
		
		
	}
	
	 
	

}

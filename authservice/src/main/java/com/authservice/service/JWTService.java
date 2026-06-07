package com.authservice.service;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;

import java.util.Date;

import org.springframework.stereotype.Service;

@Service
public class JWTService {
	
	
	private static final String SECRET_KEY = "my-key";
	private static final long EXPIRY_TIME = 86400000;
	
	public String generateJWTToken(String username, String role) {
		

		
		
		return new JWT()
				.create()
				.withSubject(username)
				.withClaim("role", role)
				.withIssuedAt(new Date())
				.withExpiresAt(new Date(System.currentTimeMillis() + EXPIRY_TIME))
				.sign(Algorithm.HMAC256(SECRET_KEY));
		
	}
	public String validateTokenAndverifyUsername(String token) {
		return JWT.require(Algorithm.HMAC256(SECRET_KEY))
				.build()
				.verify(token)
				.getSubject();
	}

}

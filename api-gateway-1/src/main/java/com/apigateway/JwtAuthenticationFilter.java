package com.apigateway;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.auth0.jwt.interfaces.Verification;

import java.util.List;
import java.util.Map;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import reactor.core.publisher.Mono;

@Component
public class JwtAuthenticationFilter implements GlobalFilter, Ordered {

	private static final String KEY = "my-key";
	
	private static final List<String> publicEndPoints = List.of(
			"/auth/api/v1/auth/login",
			"/auth/api/v1/auth/register",
			"/property/api/v1/property/search-property"
			
			);
	
	private static final Map<String, List<String>> protectedEndPoints = Map.of(
			//"/auth/api/v1/welcome/msg", List.of("ROLE_ADMIN"),
			"/micro1/message", List.of("ROLE_ADMIN")
			
			
			);
	
	
	@Override
	public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
		// TODO Auto-generated method stub
		
		String path = exchange.getRequest().getURI().getPath();
		
		if(isPublicEndPoint(path)) {
			return chain.filter(exchange);
		}
		
		
		
		
		
		
		
		
		String bearerToken = exchange.getRequest().getHeaders().getFirst("Authorization");
		
		if(bearerToken == null || !bearerToken.startsWith("Bearer ")) {
			exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
			return exchange.getResponse().setComplete();
		}
		
		String token = bearerToken.substring(7);
		
		try {
			
			 DecodedJWT jwt = JWT.require(Algorithm.HMAC256(KEY))
					.build()
					.verify(token);
			String role = jwt.getClaim("role").asString();
			
			
			System.out.println("Request Paath is "+ path);
			System.out.println("Request role is "+role);
			
			if(!isAuthorized(path, role)) {
				exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
				return exchange.getResponse().setComplete();
			}
			
		} catch (JWTVerificationException e) {
            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
            return exchange.getResponse().setComplete();
        }
		
		
		return chain.filter(exchange);
	}


	
	
	
	
	private boolean isAuthorized(String path, String role) {
		
		for(Map.Entry<String, List<String>> entry : protectedEndPoints.entrySet()) {
			String protectedPath = entry.getKey();
			List<String> allowedRole = entry.getValue();
			
			
			if(path.startsWith(protectedPath)) {
				System.out.println("Matched Protected path :"+protectedPath+"| allowed role" + allowedRole);
				return allowedRole.contains(role);
			}
			
			
			
			
			}
		
		return true;
	}






	private boolean isPublicEndPoint(String path) {

		return publicEndPoints.stream().anyMatch(path::equalsIgnoreCase);
	}
	
	
	
	@Override
	 public int getOrder() {
	        return -1;
	    }

}

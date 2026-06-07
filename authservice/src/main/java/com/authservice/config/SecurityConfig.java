package com.authservice.config;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.stereotype.Component;

import com.authservice.service.CustomUserDetailsService;

@Configuration
public class SecurityConfig {

	
	
	@Autowired
	private CustomUserDetailsService customUserDetailsService;
	@Autowired
	private JWTFilter jwtFilter;
	
	 String[] openUrl= {
		        "/api/v1/auth/register",
		        "/api/v1/auth/login",
		       // "/api/v1/welcome/msg",
		        "/api/v1/auth/update-password",
		        "/v3/api-docs/**",
		        "/swagger-ui/**",
		        "/swagger-ui.html",
		        "/swagger-resources/**",
		        "/webjars/**"
		    };
	
	@Bean
	public PasswordEncoder getEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public AuthenticationManager authManager(AuthenticationConfiguration config) throws Exception{
		return config.getAuthenticationManager();
		
	}
	
	@Bean
	public AuthenticationProvider authProvider() {
		DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider(); 
		authProvider.setUserDetailsService(customUserDetailsService);
		authProvider.setPasswordEncoder(getEncoder());
		return authProvider;
		
	}
	
	
	
	
	
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(authz -> authz
                .requestMatchers(openUrl).permitAll()
               .requestMatchers("/api/v1/welcome/msg")
               .hasRole("ADMIN")
                .anyRequest().authenticated()
            ).csrf().disable().addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class).httpBasic();
            
        return http.build();
    }
    
    
    
    
    
    
    
    
}

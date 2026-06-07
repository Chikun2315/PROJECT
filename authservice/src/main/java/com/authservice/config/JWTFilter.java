package com.authservice.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Service;
import org.springframework.web.filter.OncePerRequestFilter;

import com.authservice.service.CustomUserDetailsService;
import com.authservice.service.JWTService;

import java.io.IOException;

@Service
public class JWTFilter extends OncePerRequestFilter {
//    @Autowired
//    private JWTService jwtService;
//    @Autowired
//    private CustomUserDetailsService customUserDetailsService;

	@Autowired
	private JWTService jwtService;
	
	@Autowired
	private CustomUserDetailsService customUserDetailsService;
	
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String header = request.getHeader("Authorization");
      System.out.println(header);
        if(header  !=null && header.startsWith("Bearer ") ) {
            String jwt = header.substring(7);
            System.out.println(jwt);
            String username = jwtService.validateTokenAndverifyUsername(jwt);
            System.out.println(username);


            if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                //Step-1 load the user details present in CustomUserDetailService so dependency injection required
                var userDetails = customUserDetailsService.loadUserByUsername(username);
                //Step-2
                var authToken = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authToken);

            }
        }
filterChain.doFilter(request, response);
    }
}

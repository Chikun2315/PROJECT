package com.demoApp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class helloWorldController {
	
	@GetMapping
	public String getMessage() {
		return "hello world";
	}

}

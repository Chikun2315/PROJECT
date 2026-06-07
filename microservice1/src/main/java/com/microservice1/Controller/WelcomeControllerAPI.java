package com.microservice1.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class WelcomeControllerAPI {

	@GetMapping("/message")
	public String getMessage() {
		return "hello from property";
	}
}

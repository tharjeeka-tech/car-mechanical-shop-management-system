package com.car.car.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class Home_controller {
	
	@GetMapping("/")     // https//localhost:8080/
	public String Home() {
		
		return "Home";
	}


	@GetMapping("/Home_welcome")     // https//localhost:8080/Home_welcome
	public String Home_welcome() {
		
		return "Home_welcome";
	}


}

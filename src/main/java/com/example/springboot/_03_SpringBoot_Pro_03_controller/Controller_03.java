package com.example.springboot._03_SpringBoot_Pro_03_controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller_03 {
	
	@GetMapping("/python")
	public String wellComeUser() {
		return "I am a Python Developer";
	}
}

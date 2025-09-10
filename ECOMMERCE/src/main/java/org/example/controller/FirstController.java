package org.example.controller;

import org.example.dto.LoginDto;
import org.example.dto.UserDto;
import org.example.entity.UserEntity;
import org.example.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FirstController {
	
	
	@GetMapping("/api")
	public String firstRender() {
		return "Welcome to render";
	}
	@Autowired
	UserService service;
	
	  private static final Logger logger = LoggerFactory.getLogger(FirstController.class);
	 @PostMapping("/register")
	 public UserEntity registerUser(@RequestBody UserDto dto) {
		 return service.registerUser(dto);
	 }
	 
	 @PostMapping("/login")
	 public String userLogin(@RequestBody LoginDto dto) {
		 return service.loginUser(dto);
	 }
}

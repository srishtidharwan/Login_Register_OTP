package com.loginregister.LoginRegister.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.loginregister.LoginRegister.dto.RegisterRequestDTO;
import com.loginregister.LoginRegister.service.RegisterService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
@RequestMapping("/register")
public class RegisterController {

	
	private final RegisterService registerService;
	
	@PostMapping("/add")
	public ResponseEntity<Object> addUser(@Valid @RequestBody RegisterRequestDTO registerRequestDTO) {
		System.out.println("Inside Register Controller..");
		registerService.registerUser(registerRequestDTO);
		System.out.println("User Added successfully!");
		return ResponseEntity.ok("Success") ;
		
	}

}

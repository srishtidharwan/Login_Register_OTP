package com.loginregister.LoginRegister.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.loginregister.LoginRegister.dto.LoginRequestDTO;
import com.loginregister.LoginRegister.service.LoginService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
@RequestMapping("/login")
public class LoginController {

private final LoginService loginService;
	
	@PostMapping("/add")
	public ResponseEntity<Object> loginUser(@Valid @RequestBody LoginRequestDTO loginRequestDTO) throws Exception {
		loginService.loginUser(loginRequestDTO);
		System.out.println("Logged In successfully!");
		return ResponseEntity.ok("Logged In Successfully!") ;
		
	}
}

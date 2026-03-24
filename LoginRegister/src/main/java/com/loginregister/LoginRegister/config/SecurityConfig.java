package com.loginregister.LoginRegister.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {

	@Bean
	public PasswordEncodeTest passwordEncoder(){
	    return new PasswordEncodeTest();
	}
}

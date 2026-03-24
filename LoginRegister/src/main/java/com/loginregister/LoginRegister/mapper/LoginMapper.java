package com.loginregister.LoginRegister.mapper;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import com.loginregister.LoginRegister.config.PasswordEncodeTest;
import com.loginregister.LoginRegister.dto.LoginRequestDTO;
import com.loginregister.LoginRegister.entity.Login;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class LoginMapper {
	
	private final PasswordEncodeTest passwordEncoder;
	/*	Converting DTO TO Entity:*/
	public Login toEntity(LoginRequestDTO loginRequestDTO) {
		Login login=new Login();
		BeanUtils.copyProperties(loginRequestDTO, login);
//		login.setPassword(passwordEncoder.encode(loginRequestDTO.getPassword()));
		return login;
	}

}

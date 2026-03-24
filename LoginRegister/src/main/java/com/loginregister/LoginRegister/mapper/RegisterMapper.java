package com.loginregister.LoginRegister.mapper;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import com.loginregister.LoginRegister.config.PasswordEncodeTest;
import com.loginregister.LoginRegister.dto.RegisterRequestDTO;
import com.loginregister.LoginRegister.entity.Register;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class RegisterMapper {
	
	private final PasswordEncodeTest passwordEncodeTest;
	
	
/*	Converting DTO TO Entity:*/
	public Register toEntity(RegisterRequestDTO registerRequestDTO) {
		Register register=new Register();
		register.setContact(registerRequestDTO.getContact());
		register.setEmail(registerRequestDTO.getEmail());
		register.setName(registerRequestDTO.getName());
		register.setPassword(registerRequestDTO.getPassword());
//		register.setPassword(passwordEncodeTest.encode(registerRequestDTO.getPassword()));
		return register;
	}
	
	/*	Converting Entity To DTO:*/
//	public RegisterRequestDTO toDTO(Register register) {
//		RegisterRequestDTO registerRequestDTO=new RegisterRequestDTO();
//		Bean
//	}

}

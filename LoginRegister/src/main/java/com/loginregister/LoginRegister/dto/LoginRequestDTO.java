package com.loginregister.LoginRegister.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@RequiredArgsConstructor
@Getter
@Setter
public class LoginRequestDTO {

	@NotNull(message = "email Required!")
	private String email;

	@NotNull(message = "password Required!")
	private String password;
}

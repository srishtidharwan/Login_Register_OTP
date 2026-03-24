package com.loginregister.LoginRegister.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@RequiredArgsConstructor
@Getter
@Setter
public class RegisterRequestDTO {

	@NotNull(message = "Enter Name")
	private String name;
	
	@NotNull(message = "Enter contact")
	@Size(min=10,message = "Mobile number should be 10 digits")
	private String contact;
	
	@NotNull(message = "Enter email")
	@Email(message = "Invalid email(check .com,@)")
	private String email;
	
	@NotNull(message = "Enter password")
	@Size(min = 8,max = 16,message = "Weak Password")
	private String password;
	
	
}

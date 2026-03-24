package com.loginregister.LoginRegister.config;

import org.springframework.context.annotation.Configuration;

@Configuration
public class PasswordEncodeTest {

	    public String encode(String password) {
	        return password.toString();
	    }

	    public boolean matches(String checkpassword, String s) {
	        return checkpassword.toString().equals(s);
	    }
	}

package com.loginregister.LoginRegister.service;

import com.loginregister.LoginRegister.dto.LoginRequestDTO;


public interface LoginService {

	public void loginUser(LoginRequestDTO loginRequestDTO ) throws Exception;

}

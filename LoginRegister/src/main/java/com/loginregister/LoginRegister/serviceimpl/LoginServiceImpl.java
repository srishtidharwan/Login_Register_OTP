package com.loginregister.LoginRegister.serviceimpl;

import org.springframework.stereotype.Service;

import com.loginregister.LoginRegister.config.PasswordEncodeTest;
import com.loginregister.LoginRegister.dto.LoginRequestDTO;
import com.loginregister.LoginRegister.entity.Register;
import com.loginregister.LoginRegister.mapper.LoginMapper;
import com.loginregister.LoginRegister.repository.LoginRepository;
import com.loginregister.LoginRegister.repository.RegisterRepository;
import com.loginregister.LoginRegister.service.LoginService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class LoginServiceImpl implements LoginService{
	
	private final  LoginMapper loginMapper;
	private final PasswordEncodeTest passwordEncoder;
	private final RegisterRepository registerRepository;
	private final LoginRepository loginRepository;
	
	
	@Override
	public void loginUser(LoginRequestDTO loginRequestDTO) throws Exception {
		
		Register registeredUser=registerRepository.findByEmail(loginRequestDTO.getEmail()).orElseThrow(()->new Exception("Email Not Found"));
		
		boolean email=registerRepository.existsByEmail(loginRequestDTO.getEmail());
		if(email==true) {
      		if(passwordEncoder.matches(loginRequestDTO.getPassword(),registeredUser.getPassword()));
      		loginRepository.save(loginMapper.toEntity(loginRequestDTO));
		}
		else {
			throw new Exception("Incorrect Login Password");
		}
		
	}

}

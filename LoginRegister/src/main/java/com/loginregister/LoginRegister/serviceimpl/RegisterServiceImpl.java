package com.loginregister.LoginRegister.serviceimpl;

import org.springframework.stereotype.Service;

import com.loginregister.LoginRegister.dto.RegisterRequestDTO;
import com.loginregister.LoginRegister.entity.Register;
import com.loginregister.LoginRegister.mapper.RegisterMapper;
import com.loginregister.LoginRegister.repository.RegisterRepository;
import com.loginregister.LoginRegister.service.RegisterService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class RegisterServiceImpl implements RegisterService {



	private final RegisterRepository registerRepository;
	private final RegisterMapper registerMapper;
	private final OtpGenerator otpGenerator;




	@Override
	public void registerUser(RegisterRequestDTO registerRequestDTO) {
		System.out.println("1");
		boolean sendOtp = otpGenerator.sendOtp(registerRequestDTO.getEmail());
		if (sendOtp == true) {
			System.out.println("Sending...otp");
			System.out.println("Otp sent!!");
			Register entity = registerMapper.toEntity(registerRequestDTO);
			Register save = registerRepository.save(entity);

		}
		else {
			System.out.println("Try to resend OTP");
		}
	}

}

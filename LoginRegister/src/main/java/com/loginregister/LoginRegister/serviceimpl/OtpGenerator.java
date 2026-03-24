package com.loginregister.LoginRegister.serviceimpl;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OtpGenerator {

	private final JavaMailSender javaMailSender;
	
	public String generateOtp() {
		  int randomPin   =(int) (Math.random()*9000)+1000;
	        String otp  = String.valueOf(randomPin);
	        return otp;
	}
	
	public boolean sendOtp(String email) {
		String subject="Your Mail Verifictaion OTP:";
		String user_otp=generateOtp();
		SimpleMailMessage mailMessage = new SimpleMailMessage();
		mailMessage.setSubject(subject);
		mailMessage.setTo(email);
		mailMessage.setText(user_otp);
		try {
			javaMailSender.send(mailMessage);
			return true;

		} catch (Exception e) {
			return false;

		}
	}
	
}

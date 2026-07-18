package com.bank.authservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.mail.MailSender;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class EmailService {

    private  final JavaMailSender javaMailSender;
    private final MailSender mailSender;

    public  void sendOtp(String email,String otp){
        SimpleMailMessage simpleMailMessage=new SimpleMailMessage();
        simpleMailMessage.setTo(email);
        simpleMailMessage.setSubject("Banking OTP --- Important ");
        simpleMailMessage.setText("your banking otp is : "+otp);
        mailSender.send(simpleMailMessage);
    }

}

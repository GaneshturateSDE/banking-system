package com.bank.authservice.service;

import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class SmsService {

    @Value("${twilio.sid}")
    private  String sid;

    @Value("${twilio.token}")
    private String  token;

    @Value("${twilio.number}")
    private String fromNumber;

    @PostConstruct
    public void init(){
        Twilio.init(sid,token);
    }

   public void sendOtp(String phone,String otp){
       Message.creator(new PhoneNumber(phone),new PhoneNumber(fromNumber),"Your Banking Otp is :"+otp);
   }

}

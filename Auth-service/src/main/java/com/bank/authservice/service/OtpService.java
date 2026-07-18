package com.bank.authservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.concurrent.ThreadLocalRandom;

@RequiredArgsConstructor
@Service
public class OtpService {
    private final StringRedisTemplate stringRedisTemplate;
   private  static  final String OTP_KEY="otp";
   private static  final String META_KEY="otp_meta";
   private static final int OTP_DURATION=5;
    public  String generatorOtp(String username,String ip,String deviceId){
        String otp=String.valueOf(ThreadLocalRandom.current().nextInt(100000,999999));
         stringRedisTemplate.opsForValue().set(username,otp, Duration.ofMinutes(OTP_DURATION));
        String meta = ip + "#" + deviceId;
         stringRedisTemplate.opsForValue().set(META_KEY+username,meta,Duration.ofMinutes(OTP_DURATION));

         return otp;
    }
    public Boolean verifyOtp(String username,String otp,String ip,String deviceId){
         String storedOtp=stringRedisTemplate.opsForValue().get(username);
         String metaData=stringRedisTemplate.opsForValue().get(META_KEY+username);
        if (storedOtp == null || metaData == null) return  false;

         String parts[]=metaData.split("#");
         if(parts[0].equals(ip) && parts[1].equals(deviceId) && otp.equals(storedOtp)){
             stringRedisTemplate.delete(username);
             stringRedisTemplate.delete(META_KEY+username);
             return  true;
         }

        return false  ;
    }

}

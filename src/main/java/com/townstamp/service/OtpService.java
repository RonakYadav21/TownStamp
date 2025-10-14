package com.townstamp.service;

import java.util.Random;

import org.springframework.stereotype.Service;

import com.townstamp.config.multitenancy.TenantContext;
import com.townstamp.entity.OtpVerification;
import com.townstamp.repository.OtpVerificationRepository;

import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class OtpService {

    private final OtpVerificationRepository otpRepository;

    public String generateOtp(String mobileNumber) {
        String otp = String.valueOf(new Random().nextInt(9000) + 1000); // 4-digit OTP

        OtpVerification entity = new OtpVerification();
        entity.setMobileNumber(mobileNumber);
        entity.setOtp(otp);
        entity.setCreatedAt(LocalDateTime.now());

        otpRepository.save(entity);

        System.out.println("OTP for " + mobileNumber + " is: " + otp); // Debug
        return otp;
    }

    public boolean validateOtp(String mobileNumber, String otp) {
    	System.out.println(otp);
    	OtpVerification entity = otpRepository.findById(mobileNumber).orElse(null);
    	
        if (entity == null) return false;
        System.out.println("Tenant: " + TenantContext.getTenant());
        System.out.println("MobileNumber: " + mobileNumber);
        System.out.println("OTP in DB: " + (entity != null ? entity.getOtp() : "null"));
        System.out.println("Entered OTP: " + otp);

        // Optional: check expiry (5 minutes)
        if (entity.getCreatedAt().plusMinutes(5).isBefore(LocalDateTime.now())) {
            return false;
        }

        return entity.getOtp().trim().equals(otp.trim());
    }

    public void clearOtp(String mobileNumber) {
        otpRepository.deleteById(mobileNumber);
    }
}

package com.gl.upcycleservice.service.impl;

import com.gl.upcycleservice.entity.WorkerProfile;
import com.gl.upcycleservice.exception.ResourceNotFoundException;
import com.gl.upcycleservice.repository.WorkerProfileRepository;
import com.gl.upcycleservice.service.OtpService;
import com.gl.upcycleservice.service.WorkerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
@RequiredArgsConstructor
public class OtpServiceImpl implements OtpService {

    private final WorkerProfileRepository workerProfileRepository;
    private final WorkerService workerService;

    @Override
    public String sendOtp(Long workerProfileId) {
        WorkerProfile profile = workerProfileRepository.findById(workerProfileId)
                .orElseThrow(() -> new ResourceNotFoundException("Worker profile not found with id: " + workerProfileId));

        String otp = String.valueOf(100000 + new Random().nextInt(900000));
        profile.setOtpCode(otp);
        workerProfileRepository.save(profile);

        return "OTP sent successfully. Demo OTP: " + otp;
    }

    @Override
    public String verifyOtp(Long workerProfileId, String otp) {
        WorkerProfile profile = workerProfileRepository.findById(workerProfileId)
                .orElseThrow(() -> new ResourceNotFoundException("Worker profile not found with id: " + workerProfileId));

        if (profile.getOtpCode() == null || !profile.getOtpCode().equals(otp)) {
            throw new RuntimeException("Invalid OTP");
        }

        workerService.markOtpVerified(workerProfileId);
        return "OTP verified successfully";
    }
}
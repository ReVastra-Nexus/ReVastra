package com.gl.upcycleservice.controller;

import com.gl.upcycleservice.dto.OtpRequestDto;
import com.gl.upcycleservice.dto.OtpVerifyRequestDto;
import com.gl.upcycleservice.dto.WorkerRegistrationRequestDto;
import com.gl.upcycleservice.dto.WorkerResponseDto;
import com.gl.upcycleservice.service.OtpService;
import com.gl.upcycleservice.service.WorkerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/workers")
@RequiredArgsConstructor
public class WorkerController {

    private final WorkerService workerService;
    private final OtpService otpService;

    @PostMapping("/register")
    public ResponseEntity<WorkerResponseDto> registerWorkerProfile(
            @Valid @RequestBody WorkerRegistrationRequestDto request
    ) {
        return ResponseEntity.ok(workerService.registerWorkerProfile(request));
    }

    @GetMapping
    public ResponseEntity<List<WorkerResponseDto>> getVerifiedWorkers() {
        return ResponseEntity.ok(workerService.getVerifiedWorkers());
    }

    @GetMapping("/{workerProfileId}")
    public ResponseEntity<WorkerResponseDto> getWorkerById(@PathVariable Long workerProfileId) {
        return ResponseEntity.ok(workerService.getWorkerById(workerProfileId));
    }

    @PostMapping("/send-otp")
    public ResponseEntity<String> sendOtp(@Valid @RequestBody OtpRequestDto request) {
        return ResponseEntity.ok(otpService.sendOtp(request.getWorkerProfileId()));
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<String> verifyOtp(@Valid @RequestBody OtpVerifyRequestDto request) {
        return ResponseEntity.ok(otpService.verifyOtp(request.getWorkerProfileId(), request.getOtp()));
    }
}
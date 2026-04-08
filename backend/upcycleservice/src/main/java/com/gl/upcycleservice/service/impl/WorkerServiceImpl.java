package com.gl.upcycleservice.service.impl;

import com.gl.upcycleservice.client.UserServiceClient;
import com.gl.upcycleservice.dto.UserResponseDto;
import com.gl.upcycleservice.dto.WorkerRegistrationRequestDto;
import com.gl.upcycleservice.dto.WorkerResponseDto;
import com.gl.upcycleservice.entity.WorkerProfile;
import com.gl.upcycleservice.exception.ResourceNotFoundException;
import com.gl.upcycleservice.repository.WorkerProfileRepository;
import com.gl.upcycleservice.service.WorkerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WorkerServiceImpl implements WorkerService {

    private final WorkerProfileRepository workerProfileRepository;
    private final UserServiceClient userServiceClient;

    @Override
    public WorkerResponseDto registerWorkerProfile(WorkerRegistrationRequestDto request) {
        UserResponseDto currentUser = userServiceClient.getCurrentUserProfile();

        if (!"WORKER".equalsIgnoreCase(currentUser.getRole())) {
            throw new RuntimeException("Only WORKER role users can register worker profile");
        }

        workerProfileRepository.findByUserId(currentUser.getId())
                .ifPresent(existing -> {
                    throw new RuntimeException("Worker profile already exists for this user");
                });

        WorkerProfile profile = WorkerProfile.builder()
                .userId(currentUser.getId())
                .workerName(currentUser.getName())
                .skills(request.getSkills())
                .bio(request.getBio())
                .otpVerified(false)
                .adminApproved(Boolean.TRUE.equals(currentUser.getVerified()))
                .verifiedBadge(false)
                .rating(0.0)
                .build();

        WorkerProfile saved = workerProfileRepository.save(profile);
        return mapToDto(saved);
    }

    @Override
    public List<WorkerResponseDto> getVerifiedWorkers() {
        return workerProfileRepository.findByVerifiedBadgeTrue()
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public WorkerResponseDto getWorkerById(Long workerProfileId) {
        WorkerProfile profile = workerProfileRepository.findById(workerProfileId)
                .orElseThrow(() -> new ResourceNotFoundException("Worker profile not found with id: " + workerProfileId));
        return mapToDto(profile);
    }

    @Override
    public WorkerResponseDto markOtpVerified(Long workerProfileId) {
        WorkerProfile profile = workerProfileRepository.findById(workerProfileId)
                .orElseThrow(() -> new ResourceNotFoundException("Worker profile not found with id: " + workerProfileId));

        profile.setOtpVerified(true);
        if (Boolean.TRUE.equals(profile.getAdminApproved())) {
            profile.setVerifiedBadge(true);
        }

        WorkerProfile saved = workerProfileRepository.save(profile);
        return mapToDto(saved);
    }

    private WorkerResponseDto mapToDto(WorkerProfile profile) {
        return WorkerResponseDto.builder()
                .id(profile.getId())
                .userId(profile.getUserId())
                .workerName(profile.getWorkerName())
                .skills(profile.getSkills())
                .bio(profile.getBio())
                .otpVerified(profile.getOtpVerified())
                .adminApproved(profile.getAdminApproved())
                .verifiedBadge(profile.getVerifiedBadge())
                .rating(profile.getRating())
                .build();
    }
}
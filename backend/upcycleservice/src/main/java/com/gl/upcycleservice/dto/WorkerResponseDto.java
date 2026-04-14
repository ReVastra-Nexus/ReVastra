package com.gl.upcycleservice.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WorkerResponseDto {
    private Long id;
    private Long userId;
    private String workerName;
    private String skills;
    private String bio;
    private Boolean otpVerified;
    private Boolean adminApproved;
    private Boolean verifiedBadge;
    private Double rating;
}
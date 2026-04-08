package com.gl.upcycleservice.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "worker_profiles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WorkerProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;

    private String workerName;

    @Column(nullable = false)
    private String skills;

    @Column(nullable = false)
    private String bio;

    private Boolean otpVerified;

    private Boolean adminApproved;

    private Boolean verifiedBadge;

    private Double rating;

    private String otpCode;
}
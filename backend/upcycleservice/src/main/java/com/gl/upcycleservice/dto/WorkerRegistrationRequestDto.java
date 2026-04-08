package com.gl.upcycleservice.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WorkerRegistrationRequestDto {

    @NotBlank(message = "Skills are required")
    private String skills;

    @NotBlank(message = "Bio is required")
    private String bio;
}
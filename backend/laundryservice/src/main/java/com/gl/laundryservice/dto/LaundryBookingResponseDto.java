package com.gl.laundryservice.dto;

import com.gl.laundryservice.enums.LaundryStatus;
import com.gl.laundryservice.enums.LaundryType;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LaundryBookingResponseDto {

    private Long id;
    private Long userId;
    private Long workerId;
    private Long orderId;
    private LaundryType laundryType;
    private Integer itemCount;
    private String pickupAddress;
    private String deliveryAddress;
    private LocalDateTime pickupSlot;
    private BigDecimal estimatedPrice;
    private LaundryStatus status;
    private LocalDateTime createdAt;
}
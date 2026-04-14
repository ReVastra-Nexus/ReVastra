package com.gl.orderservice.orderservice.dto;


import com.gl.orderservice.orderservice.entity.enums.OrderStatus;
import com.gl.orderservice.orderservice.entity.enums.ServiceType;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderResponseDto {

    private Long id;
    private Long userId;
    private Long workerId;
    private ServiceType serviceType;
    private OrderStatus status;
    private BigDecimal totalAmount;
    private LocalDateTime createdAt;
    private LocalDateTime completedAt;
}
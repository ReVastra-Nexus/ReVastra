package com.gl.laundryservice.entity;

import com.gl.laundryservice.enums.LaundryStatus;
import com.gl.laundryservice.enums.LaundryType;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "laundry_bookings")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LaundryBooking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;

    private Long workerId;

    private Long orderId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LaundryType laundryType;

    @Column(nullable = false)
    private Integer itemCount;

    @Column(nullable = false)
    private String pickupAddress;

    @Column(nullable = false)
    private String deliveryAddress;

    @Column(nullable = false)
    private LocalDateTime pickupSlot;

    @Column(nullable = false)
    private BigDecimal estimatedPrice;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LaundryStatus status;

    private LocalDateTime createdAt;
}
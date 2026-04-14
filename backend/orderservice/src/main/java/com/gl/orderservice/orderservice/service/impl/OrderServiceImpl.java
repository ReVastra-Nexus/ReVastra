package com.gl.orderservice.orderservice.service.impl;


import com.gl.orderservice.orderservice.dto.OrderRequestDto;
import com.gl.orderservice.orderservice.dto.OrderResponseDto;
import com.gl.orderservice.orderservice.dto.OrderStatusUpdateRequestDto;
import com.gl.orderservice.orderservice.dto.UserResponseDto;
import com.gl.orderservice.orderservice.entity.Order;
import com.gl.orderservice.orderservice.entity.enums.OrderStatus;
import com.gl.orderservice.orderservice.exception.ResourceNotFoundException;
import com.gl.orderservice.orderservice.client.UserServiceClient;
import com.gl.orderservice.orderservice.repository.OrderRepository;
import com.gl.orderservice.orderservice.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final UserServiceClient userServiceClient;

    @Override
    public OrderResponseDto createOrder(OrderRequestDto request) {
        UserResponseDto currentUser = userServiceClient.getCurrentUserProfile();

        Order order = Order.builder()
                .userId(currentUser.getId())
                .workerId(request.getWorkerId())
                .serviceType(request.getServiceType())
                .status(OrderStatus.PENDING)
                .totalAmount(request.getTotalAmount())
                .createdAt(LocalDateTime.now())
                .build();

        Order savedOrder = orderRepository.save(order);
        return mapToDto(savedOrder);
    }

    @Override
    public OrderResponseDto getOrderById(Long orderId) {
        UserResponseDto currentUser = userServiceClient.getCurrentUserProfile();

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + orderId));

        if (!order.getUserId().equals(currentUser.getId())) {
            throw new RuntimeException("You are not authorized to access this order");
        }

        return mapToDto(order);
    }

    @Override
    public List<OrderResponseDto> getMyOrders() {
        UserResponseDto currentUser = userServiceClient.getCurrentUserProfile();

        return orderRepository.findByUserId(currentUser.getId())
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public OrderResponseDto updateOrderStatus(Long orderId, OrderStatusUpdateRequestDto request) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + orderId));

        order.setStatus(request.getStatus());

        if (request.getStatus() == OrderStatus.COMPLETED) {
            order.setCompletedAt(LocalDateTime.now());
        }

        Order updatedOrder = orderRepository.save(order);
        return mapToDto(updatedOrder);
    }

    private OrderResponseDto mapToDto(Order order) {
        return OrderResponseDto.builder()
                .id(order.getId())
                .userId(order.getUserId())
                .workerId(order.getWorkerId())
                .serviceType(order.getServiceType())
                .status(order.getStatus())
                .totalAmount(order.getTotalAmount())
                .createdAt(order.getCreatedAt())
                .completedAt(order.getCompletedAt())
                .build();
    }
}

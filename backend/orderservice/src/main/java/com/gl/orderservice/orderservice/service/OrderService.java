package com.gl.orderservice.orderservice.service;



import com.gl.orderservice.orderservice.dto.OrderRequestDto;
import com.gl.orderservice.orderservice.dto.OrderResponseDto;
import com.gl.orderservice.orderservice.dto.OrderStatusUpdateRequestDto;

import java.util.List;

public interface OrderService {
    OrderResponseDto createOrder(OrderRequestDto request);
    OrderResponseDto getOrderById(Long orderId);
    List<OrderResponseDto> getMyOrders();
    OrderResponseDto updateOrderStatus(Long orderId, OrderStatusUpdateRequestDto request);
}

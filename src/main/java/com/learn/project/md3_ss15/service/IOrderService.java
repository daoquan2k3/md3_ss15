package com.learn.project.md3_ss15.service;

import com.learn.project.md3_ss15.model.dto.CreateOrderDTO;
import com.learn.project.md3_ss15.model.entity.Order;
import com.learn.project.md3_ss15.model.entity.OrderStatus;
import com.learn.project.md3_ss15.model.response.ApiResponse;

import java.util.List;

public interface IOrderService {
    ApiResponse<List<Order>> findAll();

    ApiResponse<Order>  createOrder(CreateOrderDTO dto, String email);

    ApiResponse<List<Order>> getMyHistory(String email);

    ApiResponse<Order> updateStatus(Long orderId, OrderStatus status);
}

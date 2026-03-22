package com.learn.project.md3_ss15.service;

import com.learn.project.md3_ss15.model.dto.CreateOrderDTO;
import com.learn.project.md3_ss15.model.entity.*;
import com.learn.project.md3_ss15.model.response.ApiResponse;
import com.learn.project.md3_ss15.repository.OrderRepository;
import com.learn.project.md3_ss15.repository.ProductRepository;
import com.learn.project.md3_ss15.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderServiceImpl implements IOrderService {
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;


    @Override
    public ApiResponse<List<Order>> findAll() {
        log.info("Fetching all orders from database");
        List<Order> orders = orderRepository.findAll();
        return new ApiResponse<>(200, "Get all orders successfully", orders);
    }

    @Override
    public ApiResponse<Order> createOrder(CreateOrderDTO dto, String email) {
        log.info("Khách hàng {} đang tạo đơn hàng", email);
        User user = userRepository.findByEmail(email).orElseThrow();

        Order order = Order.builder()
                .user(user)
                .createdDate(LocalDateTime.now())
                .status(OrderStatus.PENDING)
                .totalMoney(BigDecimal.ZERO)
                .build();

        List<OrderItem> items = dto.getItems().stream().map(item -> {
            Product p = productRepository.findById(item.getProductId()).orElseThrow();
            return OrderItem.builder()
                    .order(order)
                    .product(p)
                    .quantity(item.getQuantity())
                    .priceBuy(p.getPrice())
                    .build();
        }).toList();

        BigDecimal total = items.stream()
                .map(i -> i.getPriceBuy().multiply(BigDecimal.valueOf(i.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        order.setOrderItems(items);
        order.setTotalMoney(total);

        return new ApiResponse<>(201, "Đặt hàng thành công", orderRepository.save(order));
    }

    @Override
    public ApiResponse<List<Order>> getMyHistory(String email) {
        User user = userRepository.findByEmail(email).orElseThrow();
        return new ApiResponse<>(200, "Lịch sử đơn hàng", orderRepository.findAllByUser(user));
    }

    @Override
    public ApiResponse<Order> updateStatus(Long orderId, OrderStatus status) {
        Order order = orderRepository.findById(orderId).orElseThrow();
        log.info("Cập nhật trạng thái đơn {} sang {}", orderId, status);
        order.setStatus(status);
        return new ApiResponse<>(200, "Cập nhật trạng thái thành công", orderRepository.save(order));
    }
}

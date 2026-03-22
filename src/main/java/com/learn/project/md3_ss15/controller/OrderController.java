package com.learn.project.md3_ss15.controller;

import com.learn.project.md3_ss15.model.dto.CreateOrderDTO;
import com.learn.project.md3_ss15.model.entity.Order;
import com.learn.project.md3_ss15.model.entity.OrderStatus;
import com.learn.project.md3_ss15.model.response.ApiResponse;
import com.learn.project.md3_ss15.service.IOrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor
public class OrderController {
    private final IOrderService orderService;

    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_USER')")
    public ResponseEntity<ApiResponse<Order>> create(@RequestBody CreateOrderDTO dto, Principal principal) {
        return ResponseEntity.ok(orderService.createOrder(dto, principal.getName()));
    }

    @GetMapping("/my")
    @PreAuthorize("hasAuthority('ROLE_USER')")
    public ResponseEntity<ApiResponse<List<Order>>> getMyHistory(Principal principal) {
        return ResponseEntity.ok(orderService.getMyHistory(principal.getName()));
    }

    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_STAFF')")
    public ResponseEntity<ApiResponse<List<Order>>> getAll() {
        return ResponseEntity.ok(orderService.findAll());
    }

    @PutMapping("/{id}/status")
    @PreAuthorize("hasAuthority('ROLE_STAFF')")
    public ResponseEntity<ApiResponse<Order>> updateStatus(@PathVariable Long id, @RequestParam OrderStatus status) {
        return ResponseEntity.ok(orderService.updateStatus(id, status));
    }
}

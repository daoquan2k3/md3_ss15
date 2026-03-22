package com.learn.project.md3_ss15.repository;

import com.learn.project.md3_ss15.model.entity.Order;
import com.learn.project.md3_ss15.model.entity.OrderStatus;
import com.learn.project.md3_ss15.model.entity.Product;
import com.learn.project.md3_ss15.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findAllByUser(User user);
    // Thống kê tổng tiền theo ngày
    @Query("SELECT SUM(o.totalMoney) FROM Order o WHERE o.status = 'SUCCESS' AND CAST(o.createdDate AS date) = CAST(:date AS date)")
    BigDecimal calculateRevenueByDate(LocalDateTime date);

    // Thống kê tổng tiền theo tháng/năm
    @Query("SELECT SUM(o.totalMoney) FROM Order o WHERE o.status = 'SUCCESS' AND MONTH(o.createdDate) = :month AND YEAR(o.createdDate) = :year")
    BigDecimal calculateRevenueByMonth(int month, int year);

    // Kiểm tra mua hàng cho Review Service
    boolean existsByUserAndStatusAndOrderItems_Product(User user, OrderStatus status, Product product);
}

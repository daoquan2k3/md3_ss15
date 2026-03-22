package com.learn.project.md3_ss15.service;

import com.learn.project.md3_ss15.model.response.ApiResponse;
import com.learn.project.md3_ss15.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@Slf4j
@RequiredArgsConstructor
public class ReportServiceImpl implements IReportService {
    private final OrderRepository orderRepository;


    @Override
    public ApiResponse<BigDecimal> getRevenue(String type, Integer month, Integer year) {
        BigDecimal revenue;
        LocalDateTime now = LocalDateTime.now();

        if ("month".equalsIgnoreCase(type)) {
            revenue = orderRepository.calculateRevenueByMonth(month != null ? month : now.getMonthValue(),
                    year != null ? year : now.getYear());
        } else {
            revenue = orderRepository.calculateRevenueByDate(now);
        }

        return new ApiResponse<>(200, "Báo cáo doanh thu", revenue != null ? revenue : BigDecimal.ZERO);
    }
}

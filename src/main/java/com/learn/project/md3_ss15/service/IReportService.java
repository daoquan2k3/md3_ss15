package com.learn.project.md3_ss15.service;

import com.learn.project.md3_ss15.model.response.ApiResponse;

import java.math.BigDecimal;

public interface IReportService {
    ApiResponse<BigDecimal> getRevenue(String type, Integer month, Integer year);
}

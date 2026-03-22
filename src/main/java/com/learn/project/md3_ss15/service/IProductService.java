package com.learn.project.md3_ss15.service;

import com.learn.project.md3_ss15.exception.ResourceNotFoundException;
import com.learn.project.md3_ss15.model.dto.CreateProductDTO;
import com.learn.project.md3_ss15.model.dto.UpdateProductDTO;
import com.learn.project.md3_ss15.model.entity.Product;
import com.learn.project.md3_ss15.model.response.ApiResponse;

import java.util.List;

public interface IProductService {
    ApiResponse<List<Product>> findAll();
    ApiResponse<Product> findByName(String name);
    ApiResponse<Product> findById(Long id) throws ResourceNotFoundException;
    ApiResponse<Product> create(CreateProductDTO dto);
    ApiResponse<Product> update(UpdateProductDTO dto,  Long id) throws ResourceNotFoundException;
    void deleteById(Long id) throws ResourceNotFoundException;
}

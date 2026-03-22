package com.learn.project.md3_ss15.service;

import com.learn.project.md3_ss15.exception.ResourceNotFoundException;
import com.learn.project.md3_ss15.model.dto.CreateProductDTO;
import com.learn.project.md3_ss15.model.dto.UpdateProductDTO;
import com.learn.project.md3_ss15.model.entity.Product;
import com.learn.project.md3_ss15.model.response.ApiResponse;
import com.learn.project.md3_ss15.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductServiceImpl implements IProductService {
    private final ProductRepository productRepository;
    private final ModelMapper modelMapper;

    @Override
    public ApiResponse<List<Product>> findAll() {
        log.info("Fetching all products from database");
        List<Product> products = productRepository.findAll();
        return new ApiResponse<>(200, "Get all products successfully", products);
    }

    @Override
    public ApiResponse<Product> findByName(String name) {
        log.info("Searching product by name: {}", name);
        Product p = productRepository.findByName(name)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sản phẩm có tên: " + name));
        return new ApiResponse<>(200, "Found product successfully", p);
    }

    @Override
    public ApiResponse<Product> findById(Long id) throws ResourceNotFoundException {
        log.info("Finding product with ID: {}", id);
        Product p = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sản phẩm có ID: " + id));
        return new ApiResponse<>(200, "Found product successfully", p);
    }

    @Override
    public ApiResponse<Product> create(CreateProductDTO dto) {
        log.info("Creating new product: {}", dto.getName());
        Product product = modelMapper.map(dto, Product.class);
        Product savedProduct = productRepository.save(product);
        return new ApiResponse<>(201, "Created product successfully", savedProduct);
    }

    @Override
    public ApiResponse<Product> update(UpdateProductDTO dto, Long id) throws ResourceNotFoundException {
        log.info("Updating product ID: {}", id);
        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sản phẩm để cập nhật với ID: " + id));

        modelMapper.map(dto, existingProduct);
        existingProduct.setId(id);

        Product updatedProduct = productRepository.save(existingProduct);
        return new ApiResponse<>(200, "Updated product successfully", updatedProduct);
    }

    @Override
    public void deleteById(Long id) throws ResourceNotFoundException {
        log.warn("Deleting product with ID: {}", id);
        if (!productRepository.existsById(id)) {
            throw new ResourceNotFoundException("Không tìm thấy sản phẩm để xóa với ID: " + id);
        }
        productRepository.deleteById(id);
    }
}

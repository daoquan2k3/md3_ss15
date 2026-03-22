package com.learn.project.md3_ss15.model.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class CartItemDTO {
    private Long productId;
    private Integer quantity;
}

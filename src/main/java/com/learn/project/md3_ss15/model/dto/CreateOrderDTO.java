package com.learn.project.md3_ss15.model.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
public class CreateOrderDTO {
    private List<CartItemDTO> items;
}

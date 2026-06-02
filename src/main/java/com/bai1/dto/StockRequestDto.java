package com.bai1.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StockRequestDto {

    @NotBlank
    private String sku;

    @Positive
    @jakarta.validation.constraints.NotNull
    private Integer quantity;
}
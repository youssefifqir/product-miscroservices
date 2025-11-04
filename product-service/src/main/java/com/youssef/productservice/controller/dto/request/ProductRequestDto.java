package com.youssef.productservice.controller.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductRequestDto {

    @NotBlank(message = "Product name is required")
    private String name;

    @NotNull(message = "Weight cannot be null")
    @Min(value = 0, message = "Weight cannot be negative")
    @Max(value = 100, message = "Weight must not exceed 100kg")
    private Double weight;
}
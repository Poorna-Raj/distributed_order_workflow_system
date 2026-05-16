package com.abbys.ows.data.product.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CreateProductRequest {
    @NotNull(message = "Name cannot be empty")
    private String name;

    @Min(value = 1, message = "Stock cannot be less than 1")
    private int stock;

    @Min(value = 1, message = "Price cannot be less than 1")
    private double price;
}

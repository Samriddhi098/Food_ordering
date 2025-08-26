package com.example.foodie.dto;

import jakarta.validation.constraints.Min;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class AddToCartRequest {
    @Min(1)
    private int quantity;
}
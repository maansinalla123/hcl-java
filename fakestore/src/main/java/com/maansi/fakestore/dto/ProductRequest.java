package com.maansi.fakestore.dto;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

// The data a client sends to create or update a product. It has no id, so a client can't choose one.
public record ProductRequest(

        @NotBlank(message = "Title is required")
        @Size(max = 255, message = "Title cannot be longer than 255 characters")
        String title,

        @NotNull(message = "Price is required")
        @Positive(message = "Price must be greater than 0")
        @Digits(integer = 8, fraction = 2, message = "Price can have up to 8 digits and 2 decimals")
        BigDecimal price,

        @Size(max = 2000, message = "Description cannot be longer than 2000 characters")
        String description,

        @NotBlank(message = "Category is required")
        @Size(max = 255, message = "Category cannot be longer than 255 characters")
        String category,

        @Size(max = 1000, message = "Image URL cannot be longer than 1000 characters")
        String image
) {
}

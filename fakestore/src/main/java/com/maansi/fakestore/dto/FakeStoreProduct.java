package com.maansi.fakestore.dto;

import java.math.BigDecimal;

// Matches the JSON returned by https://fakestoreapi.com/products
public record FakeStoreProduct(
        Integer id,
        String title,
        BigDecimal price,
        String description,
        String category,
        String image,
        Rating rating
) {
    public record Rating(Double rate, Integer count) {
    }
}

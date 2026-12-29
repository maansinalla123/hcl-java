package com.maansi.fakestore.repository;

import com.maansi.fakestore.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    boolean existsByTitle(String title);
}

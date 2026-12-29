package com.maansi.fakestore.service;

import com.maansi.fakestore.dto.FakeStoreProduct;
import com.maansi.fakestore.dto.ImportResult;
import com.maansi.fakestore.exception.ProductNotFoundException;
import com.maansi.fakestore.model.Product;
import com.maansi.fakestore.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

import java.time.Duration;
import java.util.List;

// Calls the public FakeStore API and can copy its products into our own database.
@Service
public class FakeStoreService {

    private final RestClient restClient;
    private final ProductRepository repository;

    public FakeStoreService(@Value("${fakestore.base-url}") String baseUrl, ProductRepository repository) {
        JdkClientHttpRequestFactory requestFactory = new JdkClientHttpRequestFactory();
        requestFactory.setReadTimeout(Duration.ofSeconds(15));

        this.restClient = RestClient.builder()
                .baseUrl(baseUrl)
                .defaultHeader("User-Agent", "fakestore-spring-boot-app")
                .requestFactory(requestFactory)
                .build();
        this.repository = repository;
    }

    public List<FakeStoreProduct> getAll() {
        FakeStoreProduct[] products = restClient.get()
                .uri("/products")
                .retrieve()
                .body(FakeStoreProduct[].class);
        return products == null ? List.of() : List.of(products);
    }

    public FakeStoreProduct getById(Integer id) {
        FakeStoreProduct product;
        try {
            product = restClient.get()
                    .uri("/products/{id}", id)
                    .retrieve()
                    .body(FakeStoreProduct.class);
        } catch (HttpClientErrorException.NotFound ex) {
            throw new ProductNotFoundException(id);
        }
        // For an unknown id, FakeStore can send an empty 200 response instead of a 404
        if (product == null) {
            throw new ProductNotFoundException(id);
        }
        return product;
    }

    // Saves FakeStore products to MySQL. Products with a title we already have are skipped.
    public ImportResult importAll() {
        int imported = 0;
        int skipped = 0;
        for (FakeStoreProduct item : getAll()) {
            if (repository.existsByTitle(item.title())) {
                skipped++;
                continue;
            }
            Product product = new Product();
            product.setTitle(item.title());
            product.setPrice(item.price());
            product.setDescription(item.description());
            product.setCategory(item.category());
            product.setImage(item.image());
            repository.save(product);
            imported++;
        }
        return new ImportResult(imported, skipped);
    }
}

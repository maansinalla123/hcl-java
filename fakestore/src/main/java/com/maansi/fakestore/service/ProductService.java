package com.maansi.fakestore.service;

import com.maansi.fakestore.dto.PageResponse;
import com.maansi.fakestore.dto.ProductRequest;
import com.maansi.fakestore.exception.ProductNotFoundException;
import com.maansi.fakestore.model.Product;
import com.maansi.fakestore.repository.ProductRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private static final int MAX_PAGE_SIZE = 100;
    private static final List<String> SORT_FIELDS = List.of("id", "title", "price", "category");

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public Product create(ProductRequest request) {
        return repository.save(copy(request, new Product()));
    }

    public List<Product> getAll() {
        return repository.findAll();
    }

    public Product getById(Integer id) {
        return repository.findById(id).orElseThrow(() -> new ProductNotFoundException(id));
    }

    public Product update(Integer id, ProductRequest request) {
        return repository.save(copy(request, getById(id)));
    }

    public void delete(Integer id) {
        repository.delete(getById(id));
    }

    public PageResponse<Product> getPage(int page, int size, String sortBy, String direction) {
        if (page < 0) {
            throw new IllegalArgumentException("page cannot be negative");
        }
        if (size < 1 || size > MAX_PAGE_SIZE) {
            throw new IllegalArgumentException("size must be between 1 and " + MAX_PAGE_SIZE);
        }
        if (!SORT_FIELDS.contains(sortBy)) {
            throw new IllegalArgumentException("sortBy must be one of " + SORT_FIELDS);
        }
        if (!direction.equalsIgnoreCase("asc") && !direction.equalsIgnoreCase("desc")) {
            throw new IllegalArgumentException("direction must be asc or desc");
        }
        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();
        return PageResponse.from(repository.findAll(PageRequest.of(page, size, sort)));
    }

    private Product copy(ProductRequest request, Product product) {
        product.setTitle(request.title());
        product.setPrice(request.price());
        product.setDescription(request.description());
        product.setCategory(request.category());
        product.setImage(request.image());
        return product;
    }
}

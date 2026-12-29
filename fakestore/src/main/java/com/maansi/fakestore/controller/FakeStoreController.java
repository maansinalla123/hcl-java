package com.maansi.fakestore.controller;

import com.maansi.fakestore.dto.FakeStoreProduct;
import com.maansi.fakestore.dto.ImportResult;
import com.maansi.fakestore.service.FakeStoreService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Data that comes from https://fakestoreapi.com
@RestController
@RequestMapping("/fakestore")
public class FakeStoreController {

    private final FakeStoreService service;

    public FakeStoreController(FakeStoreService service) {
        this.service = service;
    }

    @GetMapping("/products")
    public List<FakeStoreProduct> getAll() {
        return service.getAll();
    }

    @GetMapping("/products/{id}")
    public FakeStoreProduct getById(@PathVariable Integer id) {
        return service.getById(id);
    }

    @PostMapping("/import")
    public ImportResult importAll() {
        return service.importAll();
    }
}

package com.example.springboot4.controller;

import com.example.springboot4.dto.ProductSearchResponseV2;
import com.example.springboot4.dto.ProductV1;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @RequestMapping(value = "/search", version = "1")
    public List<ProductV1> searchProductsV1(@RequestParam String query) {
        return List.of(new ProductV1(query, "1"));
    }

    @RequestMapping(value = "/search", version = "2")
    public ProductSearchResponseV2 searchProductsV2(@RequestParam String query,
                                                    @RequestParam(defaultValue = "10") int limit) {
        return new ProductSearchResponseV2(query, "2");
    }
}

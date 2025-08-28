package com.example.springboot4.dto;

import java.io.Serializable;

public record ProductSearchResponseV2(String name, String value) {
    @Override
    public String toString() {
        return "ProductSearchResponseV2{" +
                "name='" + name + '\'' +
                ", value='" + value + '\'' +
                '}';
    }
}

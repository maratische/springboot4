package com.example.springboot4.dto;

public record ProductV1(String name, String value) {
    @Override
    public String toString() {
        return "ProductV1{" +
                "name='" + name + '\'' +
                ", value='" + value + '\'' +
                '}';
    }
}

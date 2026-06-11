package com.example.patterns.composite.without_pattern;

import java.util.Objects;

public record Product(String name, double price) {
    public Product {
        Objects.requireNonNull(name, "name");
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
    }
}

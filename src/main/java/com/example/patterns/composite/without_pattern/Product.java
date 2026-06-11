package com.example.patterns.composite.without_pattern;

import java.util.Objects;

record Product(String name, double price) {
    Product {
        Objects.requireNonNull(name, "name");
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
    }
}

package com.example.patterns.composite.with_pattern;

import java.util.Objects;

record Product(String name, double price) implements OrderComponent {
    Product {
        Objects.requireNonNull(name, "name");
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
    }

    @Override
    double getPrice() {
        return price;
    }
}

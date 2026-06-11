package com.example.patterns.composite.with_pattern;

import java.util.Objects;

public record Product(String name, double price) implements OrderComponent {
    public Product {
        Objects.requireNonNull(name, "name");
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
    }

    @Override
    public double getPrice() {
        return price;
    }
}

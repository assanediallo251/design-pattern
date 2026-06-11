package com.example.patterns.composite.without_pattern;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

final class Box {
    private final String name;
    private final List<Product> products = new ArrayList<>();
    private final List<Box> boxes = new ArrayList<>();

    Box(String name) {
        this.name = Objects.requireNonNull(name, "name");
    }

    void addProduct(Product product) {
        products.add(Objects.requireNonNull(product, "product"));
    }

    void addBox(Box box) {
        boxes.add(Objects.requireNonNull(box, "box"));
    }

    double calculateBoxTotal() {
        var total = 0.0;
        for (var product : products) {
            total += product.price();
        }
        for (var box : boxes) {
            total += box.calculateBoxTotal();
        }
        return total;
    }
}

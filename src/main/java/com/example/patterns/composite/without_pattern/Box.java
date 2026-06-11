package com.example.patterns.composite.without_pattern;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class Box {
    private final String name;
    private final List<Product> products = new ArrayList<>();
    private final List<Box> boxes = new ArrayList<>();

    public Box(String name) {
        this.name = Objects.requireNonNull(name, "name");
    }

    public void addProduct(Product product) {
        products.add(Objects.requireNonNull(product, "product"));
    }

    public void addBox(Box box) {
        boxes.add(Objects.requireNonNull(box, "box"));
    }

    public double calculateBoxTotal() {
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

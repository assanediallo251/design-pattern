package com.example.patterns.composite.with_pattern;

import java.util.List;
import java.util.Objects;

public record Box(String name, List<OrderComponent> children) implements OrderComponent {
    public Box {
        Objects.requireNonNull(name, "name");
        children = List.copyOf(children);
    }

    @Override
    public double getPrice() {
        return children.stream()
                .mapToDouble(OrderComponent::getPrice)
                .sum();
    }
}

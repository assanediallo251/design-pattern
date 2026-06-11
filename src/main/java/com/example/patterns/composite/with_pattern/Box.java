package com.example.patterns.composite.with_pattern;

import java.util.List;
import java.util.Objects;

final record Box(String name, List<OrderComponent> children) implements OrderComponent {
    Box {
        Objects.requireNonNull(name, "name");
        children = List.copyOf(children);
    }

    @Override
    double getPrice() {
        return children.stream()
                .mapToDouble(OrderComponent::getPrice)
                .sum();
    }
}

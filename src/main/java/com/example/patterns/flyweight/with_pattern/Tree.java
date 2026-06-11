package com.example.patterns.flyweight.with_pattern;

import java.util.Objects;

public record Tree(int x, int y, TreeType type) {
    public Tree {
        Objects.requireNonNull(type, "type");
    }

    public void draw() {
        type.draw(x, y);
    }
}

package com.example.patterns.flyweight.with_pattern;

import java.util.Objects;

final record Tree(int x, int y, TreeType type) {
    public Tree {
        Objects.requireNonNull(type, "type");
    }

    void draw() {
        type.draw(x, y);
    }
}

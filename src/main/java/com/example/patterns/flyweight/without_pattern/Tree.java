package com.example.patterns.flyweight.without_pattern;

import java.util.Objects;

record Tree(int x, int y, String name, String color, String texture) {
    Tree {
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(color, "color");
        Objects.requireNonNull(texture, "texture");
    }

    void draw() {
        System.out.printf("Dessin d'un arbre %s (%s, %s) à (%d, %d)%n", name, color, texture, x, y);
    }
}

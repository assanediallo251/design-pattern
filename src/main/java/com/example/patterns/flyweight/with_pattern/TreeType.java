package com.example.patterns.flyweight.with_pattern;

import java.util.Objects;

public record TreeType(String name, String color, String texture) {
    public TreeType {
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(color, "color");
        Objects.requireNonNull(texture, "texture");
    }

    public void draw(int x, int y) {
        System.out.printf("Dessin d'un arbre %s (%s, %s) à (%d, %d)%n", name, color, texture, x, y);
    }
}

package com.example.patterns.flyweight.with_pattern;

import java.util.ArrayList;
import java.util.List;

public final class Forest {
    private final List<Tree> trees = new ArrayList<>();

    public void plantTree(int x, int y, String name, String color, String texture) {
        var type = TreeFactory.getTreeType(name, color, texture);
        trees.add(new Tree(x, y, type));
    }

    public void drawForest() {
        for (var tree : trees) {
            tree.draw();
        }
    }

    public int getTreeCount() {
        return trees.size();
    }

    public static void main(String[] args) {
        var forest = new Forest();

        for (var i = 0; i < 1_000_000; i++) {
            var name = i % 2 == 0 ? "Chêne" : "Pin";
            var color = i % 2 == 0 ? "Vert foncé" : "Vert clair";
            var texture = "Texture lourde " + name;
            forest.plantTree(i, i, name, color, texture);
        }

        System.out.println("\n--- Flyweight Pattern: Avec le pattern ---");
        System.out.println("Nombre total d'arbres plantés: " + forest.getTreeCount());
        System.out.println("Nombre de types d'arbres uniques: " + TreeFactory.getNumberOfUniqueTreeTypes());
    }
}

package com.example.patterns.flyweight.with_pattern;

import java.util.HashMap;
import java.util.Map;

public final class TreeFactory {
    private static final Map<TreeKey, TreeType> treeTypes = new HashMap<>();

    private TreeFactory() {
    }

    public static TreeType getTreeType(String name, String color, String texture) {
        var key = new TreeKey(name, color, texture);
        return treeTypes.computeIfAbsent(key, ignored -> new TreeType(name, color, texture));
    }

    public static int getNumberOfUniqueTreeTypes() {
        return treeTypes.size();
    }

    private record TreeKey(String name, String color, String texture) {
    }
}

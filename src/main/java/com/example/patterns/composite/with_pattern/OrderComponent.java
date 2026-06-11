package com.example.patterns.composite.with_pattern;

public sealed interface OrderComponent permits Product, Box {
    double getPrice();
}

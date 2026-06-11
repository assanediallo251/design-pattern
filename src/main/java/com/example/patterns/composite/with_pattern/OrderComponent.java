package com.example.patterns.composite.with_pattern;

sealed interface OrderComponent permits Product, Box {
    double getPrice();
}

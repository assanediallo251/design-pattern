package com.example.patterns.composite.with_pattern;

import java.util.List;

public class Client {
    public static void main(String[] args) {
        System.out.println("\n--- Composite Pattern: Avec le pattern ---");

        var laptop = new Product("Laptop", 1200.0);
        var mouse = new Product("Mouse", 25.0);
        var keyboard = new Product("Keyboard", 75.0);

        var peripheralsBox = new Box("Peripherals", List.of(mouse, keyboard));
        var mainOrderBox = new Box("Main Order", List.of(laptop, peripheralsBox));

        System.out.println("Prix du Laptop: " + laptop.getPrice());
        System.out.println("Prix des périphériques: " + peripheralsBox.getPrice());
        System.out.println("Prix de la commande principale: " + mainOrderBox.getPrice());

        var charger = new Product("Charger", 50.0);

        var updatedMainOrderBox = new Box("Main Order (Updated)", List.of(laptop, peripheralsBox, charger));
        System.out.println("Prix de la commande principale (avec chargeur): " + updatedMainOrderBox.getPrice());
    }
}

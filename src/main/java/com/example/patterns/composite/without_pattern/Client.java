package com.example.patterns.composite.without_pattern;

public class Client {
    public static void main(String[] args) {
        var laptop = new Product("Laptop", 1200.0);
        var mouse = new Product("Mouse", 25.0);
        var keyboard = new Product("Keyboard", 75.0);

        var peripheralsBox = new Box("Peripherals");
        peripheralsBox.addProduct(mouse);
        peripheralsBox.addProduct(keyboard);

        var orderBox = new Box("Main Order");
        orderBox.addProduct(laptop);
        orderBox.addBox(peripheralsBox);

        var manualTotal = laptop.price() + peripheralsBox.calculateBoxTotal();

        System.out.println("\n--- Composite Pattern: Sans le pattern ---");
        System.out.println("Prix du Laptop: " + laptop.price());
        System.out.println("Prix des périphériques: " + peripheralsBox.calculateBoxTotal());
        System.out.println("Prix de la commande: " + orderBox.calculateBoxTotal());
        System.out.println("Calcul manuel côté client: " + manualTotal);
    }
}

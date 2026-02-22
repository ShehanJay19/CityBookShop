package com.citybookshop.model;

public class Book {

    private String id;
    private String name;
    private String category;
    private double price;
    private int stock;

    public Book(String id, String name, String category, double price, int stock) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.stock = stock;
    }

    public String toFileString() {
        return id + "," + name + "," + category + "," + price + "," + stock;
    }

    public static Book fromFileString(String line) {
        String[] parts = line.split(",");
        return new Book(
                parts[0],
                parts[1],
                parts[2],
                Double.parseDouble(parts[3]),
                Integer.parseInt(parts[4])
        );
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }
}
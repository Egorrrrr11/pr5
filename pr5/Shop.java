package ru.mirea.egor.pr5;

public class Shop implements Priceable {
    private String name;
    private double price;

    public Shop(String name, double price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Магазин: \"" + name + "\", цена: " + price + " руб.";
    }
}
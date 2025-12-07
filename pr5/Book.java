package ru.mirea.egor.pr5;

public class Book implements Priceable {
    private String title;
    private double price;

    // Конструктор, принимающий название и цену
    public Book(String title, double price) {
        this.title = title;
        this.price = price;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Книга: \"" + title + "\", цена: " + price + " руб.";
    }
}
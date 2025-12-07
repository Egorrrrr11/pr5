package ru.mirea.egor.pr5;

public class Magazine implements Priceable {
    private String name;
    private double price;

    public Magazine(String name, double price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Журнал: \"" + name + "\", цена: " + price + " руб.";
    }
}
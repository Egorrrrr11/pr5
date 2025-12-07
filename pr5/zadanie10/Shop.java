package ru.mirea.egor.pr5.zadanie10;
import java.util.*;

public class Shop {
    private List<Computer> computers = new ArrayList<>();

    public void addComputer(Computer c) {
        computers.add(c);
    }

    public boolean removeComputer(Computer c) {
        return computers.remove(c);
    }

    public List<Computer> findComputersByBrand(Brand brand) {
        return computers.stream()
                .filter(c -> c.brand == brand)
                .toList();
    }

    public void displayAll() {
        if (computers.isEmpty()) {
            System.out.println("Нет компьютеров в магазине.");
            return;
        }
        computers.forEach(System.out::println);
    }
}
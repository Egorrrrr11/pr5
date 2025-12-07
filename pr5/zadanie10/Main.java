package ru.mirea.egor.pr5.zadanie10;
import java.util.Scanner;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Shop shop = new Shop();

        System.out.println("Сколько компьютеров добавить?");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        for (int i = 0; i < n; i++) {
            System.out.println("Введите бренд (XIAOMI, HP, ASUS, LENOVO, DELL, APPLE, ALIENWARE):");
            Brand brand = Brand.valueOf(sc.nextLine().toUpperCase());

            System.out.println("Модель процессора:");
            String procModel = sc.nextLine();

            System.out.println("Тактовая частота процессора (ГГц):");
            double freq = sc.nextDouble();

            System.out.println("Оперативная память (ГБ):");
            int ram = sc.nextInt();

            System.out.println("Диагональ монитора (дюймы):");
            int diag = sc.nextInt();
            sc.nextLine(); // consume newline

            Computer comp = new Computer(
                    brand,
                    new Processor(procModel, freq),
                    new Memory(ram),
                    new Monitor(diag)
            );
            shop.addComputer(comp);
        }

        System.out.println("\nВсе компьютеры:");
        shop.displayAll();

        System.out.println("\nПоиск по бренду (например, DELL):");
        String search = sc.nextLine().toUpperCase();
        try {
            List<Computer> found = shop.findComputersByBrand(Brand.valueOf(search));
            found.forEach(System.out::println);
        } catch (IllegalArgumentException e) {
            System.out.println("Неверный бренд.");
        }
    }
}
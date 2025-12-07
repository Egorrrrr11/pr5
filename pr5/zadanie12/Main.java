package ru.mirea.egor.pr5.zadanie12;

public class Main {
    public static void main(String[] args) {
        UndoableStringBuilder usb = new UndoableStringBuilder();

        usb.append("Привет");         // Строка: "Привет"
        System.out.println(usb);      // Вывод: Привет

        usb.append(", Java!");        // Строка: "Привет, Java!"
        System.out.println(usb);      // Вывод: Привет, Java!

        usb.undo();                   // Отмена последнего действия
        System.out.println(usb);      // Вывод: Привет

        usb.undo();                   // Отмена первого действия
        System.out.println(usb);      // Вывод: (пусто)

        usb.undo();
        System.out.println("После лишнего undo: '" + usb + "'");
    }
}
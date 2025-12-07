package ru.mirea.egor.pr5.zadanie11.;

public class Main {
    public static void main(String[] args) {
        double c = 25.0;
        System.out.println(c + "°C = " + new CelsiusToKelvin().convert(c) + " K");
        System.out.println(c + "°C = " + new CelsiusToFahrenheit().convert(c) + " °F");
    }
}
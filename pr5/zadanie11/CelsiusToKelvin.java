package ru.mirea.egor.pr5.zadanie11.;

public class CelsiusToKelvin implements Convertable {
    @Override
    public double convert(double celsius) {
        return celsius + 273.15;
    }
}

class CelsiusToFahrenheit implements Convertable {
    @Override
    public double convert(double celsius) {
        return celsius * 9 / 5 + 32;
    }
}
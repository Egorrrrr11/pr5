package ru.mirea.egor.pr5.zadanie10;

public class Computer {
    Brand brand;
    Processor processor;
    Memory memory;
    Monitor monitor;

    public Computer(Brand brand, Processor p, Memory m, Monitor mon) {
        this.brand = brand;
        this.processor = p;
        this.memory = m;
        this.monitor = mon;
    }

    @Override
    public String toString() {
        return String.format("Компьютер: %s | Процессор: %s (%.1f ГГц) | Память: %d ГБ | Монитор: %d\"",
                brand, processor.model, processor.frequency, memory.capacity, monitor.diagonal);
    }
}
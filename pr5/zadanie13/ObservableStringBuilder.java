package ru.mirea.egor.pr5.zadanie13;

import java.util.*;

interface TextObserver {
    void update(String text);
}

class ObservableStringBuilder {
    private StringBuilder sb = new StringBuilder();
    private List<TextObserver> observers = new ArrayList<>();

    public void addObserver(TextObserver o) {
        observers.add(o);
    }

    public void removeObserver(TextObserver o) {
        observers.remove(o);
    }

    private void notifyObservers() {
        for (TextObserver o : observers) {
            o.update(sb.toString());
        }
    }

    public ObservableStringBuilder append(String str) {
        sb.append(str);
        notifyObservers();
        return this;
    }

    public ObservableStringBuilder delete(int start, int end) {
        sb.delete(start, end);
        notifyObservers();
        return this;
    }

    public String toString() {
        return sb.toString();
    }
}

// Пример наблюдателя
class ConsolePrinter implements TextObserver {
    @Override
    public void update(String text) {
        System.out.println("[Обновление текста]: " + text);
    }
}
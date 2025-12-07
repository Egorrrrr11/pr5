package ru.mirea.egor.pr5.zadanie13;

public class Main {
    public static void main(String[] args) {
        ObservableStringBuilder osb = new ObservableStringBuilder();

        // Подписываем анонимного наблюдателя
        osb.addObserver(new TextObserver() {
            @Override
            public void update(String text) {
                System.out.println("[Наблюдатель] Текущий текст: \"" + text + "\"");
            }
        });

        // Можно добавить второго наблюдателя
        osb.addObserver(text -> System.out.println("[Лог] Изменено на: " + text)); // через лямбду

        // Теперь каждое изменение вызовет уведомление
        osb.append("Hello");
        osb.append(" World");
        osb.delete(0, 6); // Удаляем "Hello "
    }
}
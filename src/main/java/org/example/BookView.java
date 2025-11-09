package org.example;

import java.util.List;

public class BookView {
    public void displayMenu() {
        System.out.println("\n" + " ".repeat(50));
        System.out.println("          СИСТЕМА УПРАВЛІННЯ КНИГАМИ");
        System.out.println(" ".repeat(50));
        System.out.println("  1. Знайти книги за автором");
        System.out.println("  2. Знайти книги за видавництвом");
        System.out.println("  3. Знайти книги після року");
        System.out.println("  4. Сортувати за видавництвами");
        System.out.println("  5. Показати всі книги");
        System.out.println("  6. Зберегти книги у файл");
        System.out.println("  7. Завантажити книги з файлу");
        System.out.println("\n  0. Повернутися до головного меню");
        System.out.println(" ".repeat(50));
    }

    public void displayBooks(List<Book> books, String title) {
        System.out.println("\n" + title);
        if (books.isEmpty()) {
            System.out.println("Книги не знайдені!");
            return;
        }
        System.out.println("─".repeat(120));
        books.forEach(System.out::println);
        System.out.println("─".repeat(120));
        System.out.println("Знайдено: " + books.size() + " книг(и)");
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}
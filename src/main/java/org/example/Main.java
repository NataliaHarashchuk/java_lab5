package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        FileManager fileManager = new FileManager();

        boolean running = true;

        while (running) {
            displayMainMenu();
            System.out.print("Виберіть опцію: ");

            try {
                String choice = scanner.nextLine().trim();

                switch (choice) {
                    case "1":
                        BookController bookController = new BookController();
                        bookController.run();
                        break;

                    case "2":
                        handleMaxWordsTask(scanner, fileManager);
                        break;

                    case "3":
                        handleEncryptionTask(scanner, fileManager);
                        break;

                    case "4":
                        handleHtmlAnalysisTask(scanner);
                        break;

                    case "0":
                        System.out.println("До побачення!");
                        running = false;
                        break;

                    default:
                        System.out.println("Неправильний вибір! Спробуйте ще раз.");
                }

            } catch (Exception e) {
                System.out.println("Помилка: " + e.getMessage());
            }
        }

        scanner.close();
    }

    private static void displayMainMenu() {
        System.out.println("\n" + " ".repeat(60));
        System.out.println("                    ГОЛОВНЕ МЕНЮ");
        System.out.println(" ".repeat(60));
        System.out.println("  1. Робота з книгами (Task 3 Simple OOP)");
        System.out.println("  2. Знайти рядок з максимальною кількістю слів");
        System.out.println("  3. Шифрування/дешифрування файлу");
        System.out.println("  4. Аналіз HTML тегів за URL");
        System.out.println("\n  0. Вихід");
        System.out.println(" ".repeat(60));
    }

    private static void handleMaxWordsTask(Scanner scanner, FileManager fileManager) {
        System.out.println("\n    ПОШУК РЯДКА З МАКСИМАЛЬНОЮ КІЛЬКІСТЮ СЛІВ    ");
        System.out.print("Введіть шлях до текстового файлу: ");
        String filePath = scanner.nextLine().trim();

        if (filePath.isEmpty()) {
            System.out.println("Шлях до файлу не може бути порожнім!");
            return;
        }

        try {
            String result = fileManager.findLineWithMaxWords(filePath);
            System.out.println("\n" + result);
        } catch (Exception e) {
            System.out.println("Помилка при читанні файлу: " + e.getMessage());
        }
    }

    private static void handleEncryptionTask(Scanner scanner, FileManager fileManager) {
        System.out.println("\n    ШИФРУВАННЯ/ДЕШИФРУВАННЯ ФАЙЛУ    ");
        System.out.println("1. Зашифрувати файл");
        System.out.println("2. Дешифрувати файл");
        System.out.print("Виберіть дію: ");

        String choice = scanner.nextLine().trim();

        if (!choice.equals("1") && !choice.equals("2")) {
            System.out.println("Неправильний вибір!");
            return;
        }

        try {
            System.out.print("Введіть шлях до вхідного файлу: ");
            String inputPath = scanner.nextLine().trim();

            System.out.print("Введіть шлях до вихідного файлу: ");
            String outputPath = scanner.nextLine().trim();

            System.out.print("Введіть ключовий символ (один символ): ");
            String keyStr = scanner.nextLine().trim();

            if (inputPath.isEmpty() || outputPath.isEmpty() || keyStr.isEmpty()) {
                System.out.println("Всі поля мають бути заповнені!");
                return;
            }

            char key = keyStr.charAt(0);

            if (choice.equals("1")) {
                fileManager.encryptFile(inputPath, outputPath, key);
                System.out.println("Файл успішно зашифровано!");
            } else {
                fileManager.decryptFile(inputPath, outputPath, key);
                System.out.println("Файл успішно дешифровано!");
            }

        } catch (Exception e) {
            System.out.println("Помилка при обробці файлу: " + e.getMessage());
        }
    }

    private static void handleHtmlAnalysisTask(Scanner scanner) {
        System.out.println("\n    АНАЛІЗ HTML ТЕГІВ    ");
        System.out.print("Введіть URL для аналізу (наприклад, https://example.com): ");
        String url = scanner.nextLine().trim();

        if (url.isEmpty()) {
            System.out.println("URL не може бути порожнім!");
            return;
        }

        try {
            HtmlTagCounter counter = new HtmlTagCounter();
            System.out.println("Завантаження та аналіз HTML сторінки...");

            java.util.Map<String, Integer> tags = counter.countTags(url);

            if (tags.isEmpty()) {
                System.out.println("На сторінці не знайдено жодного тега!");
                return;
            }

            counter.displayTagsLexicographically(tags);
            counter.displayTagsByFrequency(tags);

        } catch (Exception e) {
            System.out.println("Помилка при аналізі HTML: " + e.getMessage());
            System.out.println("Перевірте правильність URL та наявність інтернет-з'єднання.");
        }
    }
}
package org.example;

import java.io.*;
import java.util.List;

public class FileManager {

    public void saveBooksToFile(List<Book> books, String filePath) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            oos.writeObject(books);
            System.out.println("Дані успішно збережені у файл: " + filePath);
        }
    }

    @SuppressWarnings("unchecked")
    public List<Book> loadBooksFromFile(String filePath) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {
            List<Book> books = (List<Book>) ois.readObject();
            System.out.println("Дані успішно завантажені з файлу: " + filePath);
            return books;
        }
    }

    public String findLineWithMaxWords(String filePath) throws IOException {
        String maxLine = "";
        int maxWords = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] words = line.trim().split("\\s+");
                int wordCount = line.trim().isEmpty() ? 0 : words.length;

                if (wordCount > maxWords) {
                    maxWords = wordCount;
                    maxLine = line;
                }
            }
        }

        return maxLine.isEmpty() ? "Файл порожній або не містить слів"
                : "Рядок з максимальною кількістю слів (" + maxWords + "): " + maxLine;
    }

    public void encryptFile(String inputPath, String outputPath, char key) throws IOException {
        try (FileInputStream fis = new FileInputStream(inputPath);
             FileOutputStream fos = new FileOutputStream(outputPath)) {

            int keyShift = (int) key;
            int data;

            while ((data = fis.read()) != -1) {
                int encrypted = data + keyShift;
                fos.write(encrypted);
            }

            System.out.println("Файл зашифровано успішно: " + outputPath);
        }
    }

    public void decryptFile(String inputPath, String outputPath, char key) throws IOException {
        try (FileInputStream fis = new FileInputStream(inputPath);
             FileOutputStream fos = new FileOutputStream(outputPath)) {

            int keyShift = (int) key;
            int data;

            while ((data = fis.read()) != -1) {
                int decrypted = data - keyShift;
                fos.write(decrypted);
            }

            System.out.println("Файл дешифровано успішно: " + outputPath);
        }
    }
}
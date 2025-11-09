package org.example;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class HtmlTagCounter {

    public Map<String, Integer> countTags(String urlString) throws Exception {
        URL url = new URL(urlString);
        Map<String, Integer> tagFrequency = new HashMap<>();

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(url.openStream()))) {
            String line;
            Pattern pattern = Pattern.compile("<(\\w+)[^>]*>");

            while ((line = reader.readLine()) != null) {
                Matcher matcher = pattern.matcher(line);

                while (matcher.find()) {
                    String tag = matcher.group(1).toLowerCase();
                    tagFrequency.put(tag, tagFrequency.getOrDefault(tag, 0) + 1);
                }
            }
        }

        return tagFrequency;
    }


    public void displayTagsLexicographically(Map<String, Integer> tags) {
        System.out.println("\nТЕГИ В ЛЕКСИКОГРАФІЧНОМУ ПОРЯДКУ");

        tags.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(entry -> System.out.printf("<%s>: %d разів\n", entry.getKey(), entry.getValue()));

        System.out.println("\nЗагальна кількість унікальних тегів: " + tags.size());
    }

    public void displayTagsByFrequency(Map<String, Integer> tags) {
        System.out.println("\nТЕГИ ЗА ЧАСТОТОЮ ПОЯВИ (ЗРОСТАННЯ)");

        tags.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue()
                        .thenComparing(Map.Entry.comparingByKey()))
                .forEach(entry -> System.out.printf("<%s>: %d разів\n", entry.getKey(), entry.getValue()));

        System.out.println("\nЗагальна кількість тегів: " + tags.values().stream().mapToInt(Integer::intValue).sum());
    }
}
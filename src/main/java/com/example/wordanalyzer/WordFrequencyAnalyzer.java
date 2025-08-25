package com.example.wordanalyzer;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class WordFrequencyAnalyzer {
    public static void main(String[] args) {
        try {
            // Input file inside resources folder
            Path inputPath = Paths.get("src/main/resources/input.txt");

            // Read content
            String content = Files.readString(inputPath);

            // Convert to lowercase + remove punctuation
            content = content.toLowerCase().replaceAll("[^a-z0-9\\s]", " ");

            // Split into words
            String[] words = content.split("\\s+");

            // Count word frequency
            Map<String, Integer> frequencyMap = new HashMap<>();
            for (String word : words) {
                if (!word.isBlank()) {
                    frequencyMap.put(word, frequencyMap.getOrDefault(word, 0) + 1);
                }
            }

            // Sort by frequency desc, then alphabetically
            List<Map.Entry<String, Integer>> sortedList = new ArrayList<>(frequencyMap.entrySet());
            sortedList.sort((a, b) -> {
                int freqCompare = b.getValue().compareTo(a.getValue());
                return (freqCompare != 0) ? freqCompare : a.getKey().compareTo(b.getKey());
            });

            // Create output directory
            Path outputDir = Paths.get("target/output");
            if (!Files.exists(outputDir)) {
                Files.createDirectories(outputDir);
            }

            // Write results to file
            Path outputPath = outputDir.resolve("output.txt");
            try (BufferedWriter writer = Files.newBufferedWriter(outputPath)) {
                for (Map.Entry<String, Integer> entry : sortedList) {
                    writer.write(entry.getKey() + " : " + entry.getValue());
                    writer.newLine();
                }
            }

            System.out.println("✅ Word frequency analysis complete. Output written to " + outputPath);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

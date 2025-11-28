package com.eaglepoint.textanalyzer.service;

import com.eaglepoint.textanalyzer.model.AnalysisResponse;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Service
public class TextAnalysisService {

    private static final Pattern WORD_DELIMITER = Pattern.compile("\\P{L}+");

    public AnalysisResponse analyzeText(String text) {
        if (text == null || text.trim().isEmpty()) {
            return new AnalysisResponse(0, 0.0, List.of(), Map.of());
        }

        List<String> words = WORD_DELIMITER.splitAsStream(text)
                .map(String::trim)
                .filter(word -> !word.isEmpty())
                .map(String::toLowerCase)
                .toList();

        if (words.isEmpty()) {
            return new AnalysisResponse(0, 0.0, List.of(), Map.of());
        }

        int wordCount = words.size();

        double totalWordLength = words.stream()
                .mapToInt(String::length)
                .sum();
        double averageWordLength = totalWordLength / wordCount;
        averageWordLength = Math.round(averageWordLength * 100.0) / 100.0;

        int maxWordLength = words.stream()
                .mapToInt(String::length)
                .max()
                .orElse(0);

        List<String> longestWords = words.stream()
                .filter(word -> word.length() == maxWordLength)
                .distinct()
                .toList();

        Map<String, Integer> wordFrequency = words.stream()
                .collect(Collectors.groupingBy(word -> word, Collectors.summingInt(w -> 1)));

        return new AnalysisResponse(wordCount, averageWordLength, longestWords, wordFrequency);
    }
}

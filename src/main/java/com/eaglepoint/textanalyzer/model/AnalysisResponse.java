package com.eaglepoint.textanalyzer.model;

import java.util.List;
import java.util.Map;

public record AnalysisResponse(
    int wordCount,
    double averageWordLength,
    List<String> longestWords,
    Map<String, Integer> wordFrequency
) {
}

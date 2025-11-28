package com.eaglepoint.textanalyzer.controller;

import com.eaglepoint.textanalyzer.model.AnalysisResponse;
import com.eaglepoint.textanalyzer.model.TextRequest;
import com.eaglepoint.textanalyzer.service.TextAnalysisService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/analyze")
@CrossOrigin(origins = "*") 
public class AnalysisController {

    private final TextAnalysisService textAnalysisService;

    public AnalysisController(TextAnalysisService textAnalysisService) {
        this.textAnalysisService = textAnalysisService;
    }

    @PostMapping
    public AnalysisResponse analyzeText(@RequestBody TextRequest request) {
        return textAnalysisService.analyzeText(request.text());
    }
}

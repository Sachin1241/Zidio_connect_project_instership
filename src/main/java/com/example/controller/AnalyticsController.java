package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.DTO.AnalysticsResponse;
import com.example.service.AnalyticsService;

@RestController
@RequestMapping("/api/analytics") // ✅ Fixed spelling
public class AnalyticsController {

    @Autowired
    private AnalyticsService analyticsService;

    @GetMapping("/summary") // ✅ Fixed spelling
    public ResponseEntity<AnalysticsResponse> getSummary() {
        return ResponseEntity.ok(analyticsService.collectData());
    }
}

package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.DTO.ApplicationDTO;
import com.example.repository.ApplicationRepository;
import com.example.service.ApplicationService;
import com.example.Enum.Status;

@RestController
@RequestMapping("/api/application")
public class ApplicationController {

    @Autowired
    private ApplicationService applicationService;

    @Autowired
    private ApplicationRepository applicationRepository;

    @PostMapping("/apply")
    public ResponseEntity<ApplicationDTO> apply(@RequestBody ApplicationDTO dto) {
        return ResponseEntity.ok(applicationService.apply(dto));
    }

    @GetMapping("/student/{studentId}") // ✅ Use GET for retrieval
    public ResponseEntity<List<ApplicationDTO>> getApplicationsByStudentId(@PathVariable Long studentId) {
        return ResponseEntity.ok(applicationService.getApplicationByStudentId(studentId));
    }

    @GetMapping("/job/{jobId}") // ✅ Use GET for retrieval
    public ResponseEntity<List<ApplicationDTO>> getApplicationsByJobId(@PathVariable Long jobId) {
        return ResponseEntity.ok(applicationService.getApplicationByJobId(jobId));
    }

    @PutMapping("/{id}/status") // ✅ Use PUT for updates
    public ResponseEntity<Void> updateStatus(@PathVariable Long id, @RequestParam Status status) {
        applicationService.updateStatus(id, status);
        return ResponseEntity.noContent().build(); // 204 No Content response
    }

    @GetMapping("/internal/count")
    public ResponseEntity<Long> applicationCount() {
        return ResponseEntity.ok(applicationRepository.count());
    }
}

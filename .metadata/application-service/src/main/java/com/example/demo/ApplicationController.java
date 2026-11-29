package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/applications")
public class ApplicationController {

    @Autowired
    private JobApplicationRepository jobApplicationRepository;

    @PostMapping
    public JobApplication createApplication(@RequestBody JobApplication application) {
        return jobApplicationRepository.save(application);
    }

    @GetMapping
    public List<JobApplication> getAllApplications() {
        return jobApplicationRepository.findAll();
    }
    @PutMapping("/{id}/status")
    public JobApplication updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        JobApplication application = jobApplicationRepository.findById(id).orElse(null);

        if (application != null) {
            application.setStatus(status);
            return jobApplicationRepository.save(application);
        }

        return null;
    }
}
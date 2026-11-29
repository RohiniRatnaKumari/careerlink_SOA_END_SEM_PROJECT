package com.example.demo;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/applications")
public class ApplicationController {

    @Autowired
    private JobApplicationRepository applicationRepository;

    @PostMapping
    public JobApplication applyForJob(@RequestBody JobApplication application) {
        application.setStatus("PENDING");
        return applicationRepository.save(application);
    }

    @GetMapping
    public List<JobApplication> getAllApplications() {
        return applicationRepository.findAll();
    }

    @GetMapping("/{id}")
    public JobApplication getApplicationById(@PathVariable Long id) {
        return applicationRepository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public JobApplication updateApplication(
            @PathVariable Long id,
            @RequestBody JobApplication newApplication) {

        JobApplication application =
                applicationRepository.findById(id).orElse(null);

        if (application != null) {
            application.setJobId(newApplication.getJobId());
            application.setCandidateId(newApplication.getCandidateId());
            application.setStatus(newApplication.getStatus());
            application.setResume(newApplication.getResume());

            return applicationRepository.save(application);
        }

        return null;
    }

    @DeleteMapping("/{id}")
    public String deleteApplication(@PathVariable Long id) {

        if (applicationRepository.existsById(id)) {
            applicationRepository.deleteById(id);
            return "Application deleted successfully";
        }

        return "Application not found";
    }
}

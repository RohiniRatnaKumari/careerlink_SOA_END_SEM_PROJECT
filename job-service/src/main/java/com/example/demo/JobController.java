package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/jobs")
public class JobController {

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private Environment environment;

    @PostMapping
    public Job createJob(@RequestBody Job job) {
        return jobRepository.save(job);
    }

    @GetMapping
    public List<Job> getAllJobs() {
        System.out.println("Request handled by port: " +
                environment.getProperty("local.server.port"));

        return jobRepository.findAll();
    }

    @GetMapping("/{id}")
    public Job getJobById(@PathVariable Long id) {
        return jobRepository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Job updateJob(@PathVariable Long id, @RequestBody Job newJob) {
        Job job = jobRepository.findById(id).orElse(null);

        if (job != null) {
            job.setTitle(newJob.getTitle());
            job.setCompany(newJob.getCompany());
            job.setDescription(newJob.getDescription());
            job.setLocation(newJob.getLocation());

            return jobRepository.save(job);
        }

        return null;
    }

    @DeleteMapping("/{id}")
    public String deleteJob(@PathVariable Long id) {
        if (jobRepository.existsById(id)) {
            jobRepository.deleteById(id);
            return "Job deleted successfully";
        }

        return "Job not found";
    }
}
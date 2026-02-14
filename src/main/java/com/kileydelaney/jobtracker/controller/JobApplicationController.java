package com.kileydelaney.jobtracker.controller;

import com.kileydelaney.jobtracker.model.JobApplication;
import com.kileydelaney.jobtracker.repository.JobApplicationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
@RequiredArgsConstructor
public class JobApplicationController {

    private final JobApplicationRepository repository;

    @PostMapping
    public JobApplication createJob(@RequestBody JobApplication job) {
        return repository.save(job);
    }

    @GetMapping
    public List<JobApplication> getAllJobs() {
        return repository.findAll();
    }
}

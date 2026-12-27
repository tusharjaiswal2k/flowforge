package com.flowforge.backend.controller;

import com.flowforge.backend.service.JobService;

import jakarta.validation.Valid;

import com.flowforge.backend.model.Job;
import org.springframework.http.HttpStatus;
import com.flowforge.backend.dto.CreateJobRequest;
import com.flowforge.backend.dto.UpdateJobStatusRequest;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
public class JobController {
    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @PatchMapping("/{id}/status")
    public Job updateJobStatus(
            @PathVariable String id,
            @Valid @RequestBody UpdateJobStatusRequest request) {
        return jobService.updateJobStatus(
                id,
                request.getStatus());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Job createJob(
            @Valid @RequestBody CreateJobRequest request) {
        return jobService.createJob(
                request.getName(),
                request.getType());
    }

    @GetMapping
    public List<Job> getAllJobs() {
        return jobService.getAllJobs();
    }

    @GetMapping("/{id}")
    public Job getJobById(@PathVariable String id) {
        return jobService.getJobById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteJobById(@PathVariable String id) {
        return jobService.deleteJobById(id);
    }
}

package com.flowforge.backend.service;

import com.flowforge.backend.exception.InvalidJobStatusException;
import com.flowforge.backend.exception.JobNotFoundException;
import com.flowforge.backend.model.Job;
import com.flowforge.backend.model.JobStatus;
import com.flowforge.backend.model.JobType;
import com.flowforge.backend.repository.JobRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class JobService {
    private final JobRepository jobRepository;

    public JobService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    private boolean isValidTransition(JobStatus currentStatus, JobStatus newStatus) {
        return switch (currentStatus) {
            case PENDING -> newStatus == JobStatus.RUNNING;
            case RUNNING -> newStatus == JobStatus.COMPLETED
                    || newStatus == JobStatus.FAILED;
            case COMPLETED, FAILED -> false;
        };
    }

    public Job createJob(String name, JobType type) {
        Job job = new Job(null, name, type, JobStatus.PENDING);
        return jobRepository.save(job);
    }

    public List<Job> getAllJobs() {
        return new ArrayList<>(jobRepository.findAll());
    }

    public Job getJobById(String id) {
        return jobRepository.findById(id)
                .orElseThrow(() -> new JobNotFoundException(id));
    }

    public Job updateJobStatus(String id, JobStatus newStatus) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new JobNotFoundException(id));

        if (job.getStatus() == newStatus) {
            return job;
        }

        if (!isValidTransition(job.getStatus(), newStatus)) {
            throw new InvalidJobStatusException(job.getStatus(), newStatus);
        }

        job.setStatus(newStatus);
        return jobRepository.save(job);
    }

    public String deleteJobById(String id) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new JobNotFoundException(id));

        jobRepository.delete(job);
        return "job successfully removed";
    }
}

package com.flowforge.backend.service;

import org.springframework.stereotype.Service;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import com.flowforge.backend.exception.JobNotFoundException;
import com.flowforge.backend.model.Job;
import com.flowforge.backend.model.JobStatus;
import com.flowforge.backend.model.JobType;

import java.util.List;
import java.util.ArrayList;
import com.flowforge.backend.exception.InvalidJobStatusException;

@Service
public class JobService {
    private final ConcurrentHashMap<Long, Job> jobs = new ConcurrentHashMap<>();

    private final AtomicLong idGenerator = new AtomicLong(0);

    private boolean isValidTransition(
            JobStatus currentStatus,
            JobStatus newStatus) {
        return switch (currentStatus) {

            case PENDING -> newStatus == JobStatus.RUNNING;

            case RUNNING -> newStatus == JobStatus.COMPLETED
                    || newStatus == JobStatus.FAILED;

            case COMPLETED, FAILED -> false;
        };
    }

    public Job createJob(String name, JobType type) {
        Long id = idGenerator.incrementAndGet();

        Job job = new Job(id, name, type, JobStatus.PENDING);
        jobs.put(id, job);

        return job;
    }

    public List<Job> getAllJobs() {
        return new ArrayList<>(jobs.values());
    }

    public Job getJobById(Long id) {
        Job job = jobs.get(id);
        if (job == null) {
            throw new JobNotFoundException(id);
        }
        return job;
    }

    public Job updateJobStatus(Long id, JobStatus newStatus) {

        return jobs.compute(id, (key, job) -> {

            if (job == null) {
                throw new JobNotFoundException(id);
            }

            if (job.getStatus() == newStatus) {
                return job;
            }

            if (!isValidTransition(job.getStatus(), newStatus)) {
                throw new InvalidJobStatusException(
                        job.getStatus(),
                        newStatus);
            }

            return new Job(
                    job.getId(),
                    job.getName(),
                    job.getType(),
                    newStatus);
        });
    }

    public String deleteJobById(Long id) {
        Job remove = jobs.remove(id);
        if (remove == null) {
            throw new JobNotFoundException(id);
        }
        return "job successfully removed";
    }
}

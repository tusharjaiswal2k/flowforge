package com.flowforge.backend.service;

import org.springframework.stereotype.Service;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import com.flowforge.backend.model.Job;
import com.flowforge.backend.model.JobStatus;
import java.util.List;
import java.util.ArrayList;


@Service
public class JobService {
    private final ConcurrentHashMap<Long, Job> jobs = new ConcurrentHashMap<>();

    private final AtomicLong idGenerator = new AtomicLong(0);

    public Job createJob(String name, String type){
        Long id = idGenerator.incrementAndGet();

        Job job = new Job(id,name,type,JobStatus.PENDING);
        jobs.put(id,job);

        return job;
    }

    public List<Job> getAllJobs() {
        return new ArrayList<>(jobs.values());
    }

    public Job getJobById(Long id) {
        return jobs.get(id);
    }

    public String deleteJobById(Long id){
        jobs.remove(id);
        return "job successfully removed";
    }
}

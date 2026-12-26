package com.flowforge.backend.model;

public class Job {
    private Long id;
    private String name;
    private JobType type;
    private JobStatus status;

    public Job(Long id, String name, JobType type, JobStatus status) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public JobType getType() {
        return type;
    }

    public void setType(JobType type) {
        this.type = type;
    }

    public JobStatus getStatus() {
        return status;
    }

    public void setStatus(JobStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Job{id=" + id
                + ", name='" + name + "'"
                + ", type='" + type + "'"
                + ", status=" + status + "}";
    }
}
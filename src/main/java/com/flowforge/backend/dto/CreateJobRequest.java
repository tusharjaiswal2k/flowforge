package com.flowforge.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import com.flowforge.backend.model.JobType;

public class CreateJobRequest {
    @NotBlank(message = "job name is required")
    @Size(max = 100, message = "job name cannot exceed 100 characters")
    private String name;

    @NotNull(message = "Job type is required")
    private JobType type;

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
}

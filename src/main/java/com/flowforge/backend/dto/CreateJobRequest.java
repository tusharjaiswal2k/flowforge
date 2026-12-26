package com.flowforge.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CreateJobRequest {
    @NotBlank(message = "job name is required")
    @Size(max = 100, message = "job name cannot exceed 100 characters")
    private String name;

    @NotBlank(message = "Job type is required")
    private String type;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}

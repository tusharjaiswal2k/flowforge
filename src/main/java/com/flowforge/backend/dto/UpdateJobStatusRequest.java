package com.flowforge.backend.dto;

import com.flowforge.backend.model.JobStatus;
import jakarta.validation.constraints.NotNull;

public class UpdateJobStatusRequest {
    @NotNull(message = "Job status is required")
    private JobStatus status;

    public JobStatus getStatus() {
        return status;
    }

    public void setStatus(JobStatus status) {
        this.status = status;
    }
}

package com.flowforge.backend.exception;

import com.flowforge.backend.model.JobStatus;

public class InvalidJobStatusException extends RuntimeException {

    public InvalidJobStatusException(
            JobStatus currentStatus,
            JobStatus newStatus) {
        super(
                "Cannot change job status from "
                        + currentStatus + " to " + newStatus);
    }
}
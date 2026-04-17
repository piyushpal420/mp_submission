package com.ganache.mp_submission.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SubmissionResponse {

    private String verdict;
    private Long executionTimeMs;

    public SubmissionResponse(String verdict, Long executionTimeMs) {
        this.verdict = verdict;
        this.executionTimeMs = executionTimeMs;
    }

}
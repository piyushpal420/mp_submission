package com.ganache.mp_submission.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
public class SubmissionEntryResponse {

    private Long id;
    private Long userId;
    private Long problemId;
    private String language;
    private String sourceCode;
    private String verdict;
    private Long executionTimeMs;
    private String stdout;
    private String aiResponse;
    private LocalDateTime createdAt;
}

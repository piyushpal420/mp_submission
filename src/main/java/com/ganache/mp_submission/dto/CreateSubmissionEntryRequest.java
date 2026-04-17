package com.ganache.mp_submission.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateSubmissionEntryRequest {

    @NotNull
    private Long userId;

    @NotNull
    private Long problemId;

    @NotBlank
    private String language;

    @NotBlank
    private String sourceCode;

    @NotBlank
    private String verdict;

    private Long executionTimeMs;

    private String stdout;

    private String aiResponse;
}

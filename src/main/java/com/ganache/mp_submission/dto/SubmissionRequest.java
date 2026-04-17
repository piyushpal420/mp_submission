package com.ganache.mp_submission.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class SubmissionRequest {

    @NotNull
    private Long problemId;

    @NotBlank
    private String language;

    @NotBlank
    private String sourceCode;

}
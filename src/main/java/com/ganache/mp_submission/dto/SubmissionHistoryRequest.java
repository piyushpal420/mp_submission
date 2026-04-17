package com.ganache.mp_submission.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SubmissionHistoryRequest {

    @NotNull
    private Long userId;

    @NotNull
    private Long problemId;
}

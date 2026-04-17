package com.ganache.mp_submission.controller;

import com.ganache.mp_submission.dto.CreateSubmissionEntryRequest;
import com.ganache.mp_submission.dto.SubmissionEntryResponse;
import com.ganache.mp_submission.dto.SubmissionHistoryRequest;
import com.ganache.mp_submission.dto.SubmissionRequest;
import com.ganache.mp_submission.dto.SubmissionResponse;
import com.ganache.mp_submission.service.SubmissionService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class SubmissionController {

    private final SubmissionService submissionService;

    public SubmissionController(SubmissionService submissionService) {
        this.submissionService = submissionService;
    }

    @PostMapping("/submission")
    public SubmissionEntryResponse createSubmissionEntry(
            @Valid @RequestBody CreateSubmissionEntryRequest request) {

        return submissionService.createSubmissionEntry(request);
    }

    @GetMapping("/submission")
    public List<SubmissionEntryResponse> getSubmissionHistory(
            @RequestParam Long userId,
            @RequestParam Long problemId) {

        SubmissionHistoryRequest request = new SubmissionHistoryRequest();
        request.setUserId(userId);
        request.setProblemId(problemId);

        return submissionService.getSubmissionHistory(request);
    }

    @PostMapping("/submit")
    public SubmissionResponse submit(
            @RequestHeader("Authorization") String authHeader,
            @Valid @RequestBody SubmissionRequest request) {

        return submissionService.submit(authHeader, request);
    }
}

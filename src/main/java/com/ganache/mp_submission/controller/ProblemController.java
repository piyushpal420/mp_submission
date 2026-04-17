package com.ganache.mp_submission.controller;

import com.ganache.mp_submission.dto.CreateProblemRequest;
import com.ganache.mp_submission.service.SubmissionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/problems")
public class ProblemController {

    private final SubmissionService submissionService;

    public ProblemController(SubmissionService submissionService) {
        this.submissionService = submissionService;
    }

    @PostMapping
    public Long createProblem(@RequestBody CreateProblemRequest request) {
        return submissionService.createProblem(request);
    }
}
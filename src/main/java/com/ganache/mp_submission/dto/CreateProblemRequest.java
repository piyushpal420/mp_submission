package com.ganache.mp_submission.dto;

import lombok.Data;

import java.util.List;

@Data
public class CreateProblemRequest {

    private String title;
    private Integer timeLimitSeconds;
    private String editorial;
    private String solution;
    private String description;
    private String difficulty;
    private String boilerplate;


    private List<TestCaseDTO> testCases;

    @Data
    public static class TestCaseDTO {
        private String input;
        private String expectedOutput;
    }
}
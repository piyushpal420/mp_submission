package com.ganache.mp_submission.dto;

public class CodeRunRequest {

    private String language;
    private String sourceCode;
    private String input;
    private Integer timeoutSeconds;

    public CodeRunRequest(String language, String sourceCode, String input, Integer timeoutSeconds) {
        this.language = language;
        this.sourceCode = sourceCode;
        this.input = input;
        this.timeoutSeconds = timeoutSeconds;
    }

    public String getLanguage() { return language; }
    public String getSourceCode() { return sourceCode; }
    public String getInput() { return input; }
    public Integer getTimeoutSeconds() { return timeoutSeconds; }
}
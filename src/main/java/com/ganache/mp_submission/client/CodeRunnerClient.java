package com.ganache.mp_submission.client;


import com.ganache.mp_submission.dto.CodeRunRequest;
import com.ganache.mp_submission.dto.CodeRunResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class CodeRunnerClient {

    private final RestTemplate restTemplate;

    @Value("${code-runner.base-url}")
    private String codeRunnerBaseUrl;

    public CodeRunnerClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public CodeRunResponse run(CodeRunRequest request) {

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<CodeRunRequest> entity = new HttpEntity<>(request, headers);

        try {
            ResponseEntity<CodeRunResponse> response =
                    restTemplate.postForEntity(
                            codeRunnerBaseUrl + "/run",
                            entity,
                            CodeRunResponse.class
                    );

            return response.getBody();

        } catch (Exception e) {
            throw new RuntimeException("Code runner unavailable");
        }
    }
}

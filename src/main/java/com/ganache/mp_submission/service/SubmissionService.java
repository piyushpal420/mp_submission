package com.ganache.mp_submission.service;

import com.ganache.mp_submission.client.AuthClient;
import com.ganache.mp_submission.client.CodeRunnerClient;
import com.ganache.mp_submission.dto.*;
import com.ganache.mp_submission.entity.*;
import com.ganache.mp_submission.repository.*;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SubmissionService {

    private final AuthClient authClient;
    private final CodeRunnerClient codeRunnerClient;
    private final ProblemRepository problemRepository;
    private final TestCaseRepository testCaseRepository;
    private final SubmissionRepository submissionRepository;
    private final UserRepository userRepository;


    public SubmissionService(AuthClient authClient,
            CodeRunnerClient codeRunnerClient,
            ProblemRepository problemRepository,
            TestCaseRepository testCaseRepository,
            SubmissionRepository submissionRepository,
            UserRepository userRepository) {
        this.authClient = authClient;
        this.codeRunnerClient = codeRunnerClient;
        this.problemRepository = problemRepository;
        this.testCaseRepository = testCaseRepository;
        this.submissionRepository = submissionRepository;
        this.userRepository = userRepository;
    }

    public SubmissionResponse submit(String authHeader, SubmissionRequest request) {

        Long userId = authClient.validate(authHeader);
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Problem problem = problemRepository.findById(request.getProblemId())
                .orElseThrow(() -> new RuntimeException("Problem not found"));

        List<TestCase> testCases = testCaseRepository.findByProblem_IdOrderByIdAsc(problem.getId());

        String verdict = "AC";
        long maxExecutionTime = 0;
        String finalStdout = "";

        for (TestCase testCase : testCases) {

            CodeRunRequest codeRunRequest = new CodeRunRequest(
                    request.getLanguage(),
                    request.getSourceCode(),
                    testCase.getInput(),
                    problem.getTimeLimitSeconds());

            CodeRunResponse response = codeRunnerClient.run(codeRunRequest);

            maxExecutionTime = Math.max(maxExecutionTime, response.getExecutionTimeMs());
            finalStdout = response.getStdout();

            if (response.getExitCode() == -1) {
                verdict = "TLE";
                break;
            }

            if (response.getExitCode() != 0) {
                verdict = "RE";
                break;
            }

            String actual = response.getStdout() == null ? "" : response.getStdout().trim();
            String expected = testCase.getExpectedOutput() == null ? "" : testCase.getExpectedOutput().trim();

            if (!actual.strip().equals(expected.strip())) {
                verdict = "WA";
                break;
            }
        }

        // Keep the persistence path here so it can be re-enabled later,
        // but /submit currently behaves as a judge-only endpoint.
        Submission submission = new Submission();
        submission.setUser(user);
        submission.setProblem(problem);
        submission.setLanguage(request.getLanguage());
        submission.setSourceCode(request.getSourceCode());
        submission.setVerdict(verdict);
        submission.setExecutionTimeMs(maxExecutionTime);
        submission.setStdout(finalStdout);
        submission.setCreatedAt(LocalDateTime.now());

        // submissionRepository.save(submission);

        return new SubmissionResponse(verdict, maxExecutionTime);
    }

    public SubmissionEntryResponse createSubmissionEntry(CreateSubmissionEntryRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Problem problem = problemRepository.findById(request.getProblemId())
                .orElseThrow(() -> new RuntimeException("Problem not found"));

        Submission submission = Submission.builder()
                .user(user)
                .problem(problem)
                .language(request.getLanguage())
                .sourceCode(request.getSourceCode())
                .verdict(request.getVerdict())
                .executionTimeMs(request.getExecutionTimeMs())
                .stdout(request.getStdout())
                .aiResponse(request.getAiResponse())
                .build();

        Submission savedSubmission = submissionRepository.save(submission);
        return toSubmissionEntryResponse(savedSubmission);
    }

    public List<SubmissionEntryResponse> getSubmissionHistory(SubmissionHistoryRequest request) {
        return submissionRepository.findByUser_IdAndProblem_IdOrderByCreatedAtDescIdDesc(
                        request.getUserId(),
                        request.getProblemId())
                .stream()
                .map(this::toSubmissionEntryResponse)
                .toList();
    }

    public Long createProblem(CreateProblemRequest request) {

        Problem problem = Problem.builder()
                .title(request.getTitle())
                .description(request.getDescription()) // NEW
                .difficulty(request.getDifficulty())   // NEW
                .timeLimitSeconds(request.getTimeLimitSeconds())
                .boilerplate(request.getBoilerplate()) // NEW
                .editorial(request.getEditorial())
                .solution(request.getSolution())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())        // NEW
                .build();


        Problem savedProblem = problemRepository.save(problem);

        for (CreateProblemRequest.TestCaseDTO tc : request.getTestCases()) {

            TestCase testCase = TestCase.builder()
                    .problem(savedProblem)
                    .input(tc.getInput())
                    .expectedOutput(tc.getExpectedOutput())
                    .build();

            testCaseRepository.save(testCase);
        }

        return savedProblem.getId();
    }

    private SubmissionEntryResponse toSubmissionEntryResponse(Submission submission) {
        return new SubmissionEntryResponse(
                submission.getId(),
                submission.getUser().getId(),
                submission.getProblem().getId(),
                submission.getLanguage(),
                submission.getSourceCode(),
                submission.getVerdict(),
                submission.getExecutionTimeMs(),
                submission.getStdout(),
                submission.getAiResponse(),
                submission.getCreatedAt());
    }
}

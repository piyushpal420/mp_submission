package com.ganache.mp_submission.repository;

import com.ganache.mp_submission.entity.Submission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SubmissionRepository extends JpaRepository<Submission, Long> {

    List<Submission> findByUser_IdAndProblem_IdOrderByCreatedAtDescIdDesc(Long userId, Long problemId);
}

package com.ganache.mp_submission.repository;

import com.ganache.mp_submission.entity.TestCase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TestCaseRepository extends JpaRepository<TestCase, Long> {

    List<TestCase> findByProblem_IdOrderByIdAsc(Long problemId);

}

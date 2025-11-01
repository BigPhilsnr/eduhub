package com.eduhub.repository;

import com.eduhub.model.Submission;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SubmissionRepository extends JpaRepository<Submission, Long> {

    List<Submission> findByStudentId(Long studentId);

    List<Submission> findByQuizId(Long quizId);

    Optional<Submission> findByStudentIdAndQuizId(Long studentId, Long quizId);
}
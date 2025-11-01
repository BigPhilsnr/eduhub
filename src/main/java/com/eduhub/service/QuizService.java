package com.eduhub.service;

import com.eduhub.model.Question;
import com.eduhub.model.Quiz;
import com.eduhub.model.Submission;
import com.eduhub.model.User;
import com.eduhub.repository.QuestionRepository;
import com.eduhub.repository.QuizRepository;
import com.eduhub.repository.SubmissionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class QuizService {

    @Autowired
    private QuizRepository quizRepository;

    @Autowired
    private QuestionRepository questionRepository;

    @Autowired
    private SubmissionRepository submissionRepository;

    public List<Quiz> getAllQuizzes() {
        return quizRepository.findAll();
    }

    public Optional<Quiz> getQuizById(Long id) {
        return quizRepository.findById(id);
    }

    public Quiz createQuiz(Quiz quiz) {
        return quizRepository.save(quiz);
    }

    public Quiz updateQuiz(Quiz quiz) {
        return quizRepository.save(quiz);
    }

    public void deleteQuiz(Long id) {
        quizRepository.deleteById(id);
    }

    public Submission submitQuiz(User student, Quiz quiz, Map<Long, Integer> answers) {
        Submission submission = new Submission(student, quiz, answers);
        double score = calculateScore(quiz, answers);
        submission.setScore(score);
        return submissionRepository.save(submission);
    }

    private double calculateScore(Quiz quiz, Map<Long, Integer> answers) {
        List<Question> questions = quiz.getQuestions();
        int correct = 0;
        for (Question q : questions) {
            Integer selected = answers.get(q.getId());
            if (selected != null && selected.equals(q.getCorrectAnswer())) {
                correct++;
            }
        }
        return (double) correct / questions.size() * 100;
    }
}
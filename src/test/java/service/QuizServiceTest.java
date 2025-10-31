package service;

import model.Question;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class QuizServiceTest {

    @Test
    void testQuestionsLoaded() {
        QuizService quiz = new QuizService("questions.json");
        List<Question> questions = quiz.getQuestions();
        Assertions.assertFalse(questions.isEmpty(), "Questions should not be empty");
    }

    @Test
    void testQuestionCorrectness() {
        Question q = new Question("Test Q", List.of("A", "B"), 1);
        Assertions.assertTrue(q.isCorrect(1));
        Assertions.assertFalse(q.isCorrect(0));
    }

    @Test
    void testQuizScoring() {
        QuizService quiz = new QuizService("questions.json");
        Assertions.assertEquals(0, quiz.getScore());
    }
}

package app;

import service.QuizService;

public class QuizApp {
    public static void main(String[] args) {
        QuizService quiz = new QuizService("questions.json");
        quiz.startQuiz();
    }
}


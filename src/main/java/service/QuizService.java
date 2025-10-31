package service;

import model.Question;
import util.JsonLoader;

import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class QuizService {
    private List<Question> questions;
    private int score = 0;

    public QuizService(String jsonFile) {
        this.questions = JsonLoader.loadQuestions(jsonFile);
        Collections.shuffle(questions);
    }

    public void startQuiz() {
        Scanner scanner = new Scanner(System.in);

        for (Question q : questions) {
            System.out.println("\n" + q.getQuestionText());
            List<String> opts = q.getOptions();
            for (int i = 0; i < opts.size(); i++) {
                System.out.println((i + 1) + ". " + opts.get(i));
            }

            System.out.print("Your answer: ");
            int answer = scanner.nextInt() - 1;

            if (q.isCorrect(answer)) {
                System.out.println("✅ Correct!");
                score++;
            } else {
                System.out.println("❌ Wrong! Correct answer: " + opts.get(q.getCorrectAnswer()));
            }
        }

        System.out.println("\nYour Score: " + score + " / " + questions.size());
        scanner.close();
    }

    // For testing
    public int getScore() {
        return score;
    }

    public List<Question> getQuestions() {
        return questions;
    }
}

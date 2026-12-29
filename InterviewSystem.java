import java.util.Scanner;

public class InterviewSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] questions = {
            "What is Java?",
            "What is OOP?",
            "What is inheritance?",
            "What is polymorphism?",
            "What is encapsulation?"
        };

        String[] keywords = {
            "programming",
            "object",
            "class",
            "many",
            "data"
        };

        int score = 0;

        System.out.println("===== JAVA INTERVIEW SYSTEM =====");

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.println("\nWelcome " + name);
        System.out.println("Interview Type: Java Technical Interview");

        for (int i = 0; i < questions.length; i++) {
            System.out.println("\nQuestion " + (i + 1));
            System.out.println(questions[i]);

            System.out.print("Your Answer: ");
            String answer = sc.nextLine().toLowerCase();

            if (answer.contains(keywords[i])) {
                System.out.println("Good Answer!");
                score += 20;
            } else {
                System.out.println("Your answer needs improvement.");
            }
        }

        System.out.println("\n===== INTERVIEW RESULT =====");
        System.out.println("Candidate: " + name);
        System.out.println("Score: " + score + "/100");

        if (score >= 80) {
            System.out.println("Performance: Excellent");
        } else if (score >= 60) {
            System.out.println("Performance: Good");
        } else if (score >= 40) {
            System.out.println("Performance: Average");
        } else {
            System.out.println("Performance: Needs Improvement");
        }

        System.out.println("Thank you for attending the interview!");

        sc.close();
    }
}
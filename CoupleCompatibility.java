import java.util.Scanner;

class Couple {
    private String person1;
    private String person2;

    public Couple(String person1, String person2) {
        this.person1 = person1;
        this.person2 = person2;
    }

    public int calculateCompatibility() {
        int score = 0;

        String combined = (person1 + person2).toLowerCase();

        for (char c : combined.toCharArray()) {
            score += c;
        }

        return (score % 51) + 50; // Generates score between 50 and 100
    }

    public void displayResult() {
        int compatibility = calculateCompatibility();

        System.out.println("\n----- Couple Compatibility Report -----");
        System.out.println("Person 1: " + person1);
        System.out.println("Person 2: " + person2);
        System.out.println("Compatibility Score: " + compatibility + "%");

        if (compatibility >= 90)
            System.out.println("Perfect Match ❤️");
        else if (compatibility >= 75)
            System.out.println("Great Couple 😊");
        else if (compatibility >= 60)
            System.out.println("Good Understanding 👍");
        else
            System.out.println("Needs More Communication 💬");
    }
}

public class CoupleCompatibility {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter First Person Name: ");
        String name1 = sc.nextLine();

        System.out.print("Enter Second Person Name: ");
        String name2 = sc.nextLine();

        Couple couple = new Couple(name1, name2);
        couple.displayResult();

        sc.close();
    }
}
import java.util.Scanner;

public class AIVideoGenerator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== AI VIDEO GENERATOR ===");

        System.out.print("Enter video topic: ");
        String topic = sc.nextLine();

        System.out.println("\nChoose Video Style:");
        System.out.println("1. Cinematic");
        System.out.println("2. Educational");
        System.out.println("3. Animation");
        System.out.println("4. Motivational");

        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        System.out.print("Enter video duration in seconds: ");
        int duration = sc.nextInt();

        String style;

        switch (choice) {
            case 1:
                style = "Cinematic";
                break;
            case 2:
                style = "Educational";
                break;
            case 3:
                style = "Animation";
                break;
            case 4:
                style = "Motivational";
                break;
            default:
                style = "General";
        }

        if (duration <= 0) {
            System.out.println("Invalid duration!");
            return;
        }

        System.out.println("\n=== GENERATED VIDEO PLAN ===");

        System.out.println("Topic: " + topic);
        System.out.println("Style: " + style);
        System.out.println("Duration: " + duration + " seconds");

        int scenes = (duration + 9) / 10;

        for (int i = 1; i <= scenes; i++) {
            System.out.println("\nScene " + i);
            System.out.println("Visual: " + style +
                    " video showing " + topic);

            System.out.println("Camera: Smooth movement");
            System.out.println("Lighting: High quality");

            if (i == 1) {
                System.out.println("Narration: Welcome to " + topic);
            } else if (i == scenes) {
                System.out.println("Narration: Thank you for watching!");
            } else {
                System.out.println("Narration: Let's explore " + topic);
            }
        }

        System.out.println("\nVideo script generated successfully!");

        sc.close();
    }
}
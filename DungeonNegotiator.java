import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class DungeonNegotiator {
    public static void main(String[] args) throws IOException {
        Scanner input = new Scanner(System.in);
        int dragonMood = 5; // 0 = angry, 10 = friendly
        String[] choices = {
            "offer a riddle",
            "compliment the dragon",
            "offer a shiny coin",
            "threaten the dragon"
        };

        try (FileWriter log = new FileWriter("game_training_data.jsonl", true)) {
            System.out.println("A dragon guards a treasure. Pick a negotiation move:");

            for (String choice : choices) {
                System.out.println("- " + choice);
            }

            while (dragonMood > 0 && dragonMood < 10) {
                System.out.print("\nYour move: ");
                String move = input.nextLine().trim().toLowerCase();

                int change = switch (move) {
                    case "offer a riddle" -> 1;
                    case "compliment the dragon" -> 2;
                    case "offer a shiny coin" -> 1;
                    case "threaten the dragon" -> -3;
                    default -> 0;
                };

                dragonMood = Math.max(0, Math.min(10, dragonMood + change));
                int reward = change > 0 ? 1 : change < 0 ? -1 : 0;

                log.write("{\"game\":\"dungeon_negotiator\","
                        + "\"dragon_mood\":" + dragonMood + ","
                        + "\"player_move\":\"" + move + "\","
                        + "\"reward\":" + reward + "}\n");

                if (dragonMood >= 10) {
                    System.out.println("The dragon likes you and shares the treasure!");
                } else if (dragonMood <= 0) {
                    System.out.println("The dragon gets angry and guards the treasure.");
                } else {
                    System.out.println("Dragon mood: " + dragonMood + "/10");
                }
            }
        }
    }
}
import java.util.Scanner;
import java.util.Random;

public class AvengersDoomsday {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        String[] heroes = {
            "Thor", "Iron Man", "Captain America",
            "Doctor Strange", "Spider-Man", "Hulk"
        };

        String[] powers = {
            "Thunder Strike", "Laser Blast", "Shield Attack",
            "Magic Spell", "Web Attack", "Hulk Smash"
        };

        System.out.println("================================");
        System.out.println("      AVENGERS: DOOMSDAY");
        System.out.println("================================");

        System.out.println("\nDoctor Doom is attacking Earth!");
        System.out.println("Choose your Avenger:\n");

        for (int i = 0; i < heroes.length; i++) {
            System.out.println((i + 1) + ". " + heroes[i]);
        }

        System.out.print("\nEnter your choice: ");
        int choice = sc.nextInt();

        if (choice < 1 || choice > 6) {
            System.out.println("Invalid hero selection!");
            sc.close();
            return;
        }

        String hero = heroes[choice - 1];
        String power = powers[choice - 1];

        int heroHealth = 100;
        int doomHealth = 150;
        int specialUses = 3;

        System.out.println("\nYou selected " + hero);
        System.out.println("Special Power: " + power);

        System.out.println("\nTHE FINAL BATTLE BEGINS!");

        while (heroHealth > 0 && doomHealth > 0) {

            System.out.println("\n---------------------------");
            System.out.println(hero + " Health: " + heroHealth);
            System.out.println("Doctor Doom Health: " + doomHealth);
            System.out.println("---------------------------");

            System.out.println("1. Normal Attack");
            System.out.println("2. Special Power");
            System.out.println("3. Defend");

            System.out.print("Choose action: ");
            int action = sc.nextInt();

            int damage = 0;
            boolean defending = false;

            if (action == 1) {
                damage = random.nextInt(16) + 10;
                System.out.println(hero + " attacks Doctor Doom!");
            } 
            else if (action == 2) {
                if (specialUses > 0) {
                    damage = random.nextInt(21) + 25;
                    specialUses--;

                    System.out.println(hero + " uses " + power + "!");
                    System.out.println("Special powers left: " + specialUses);
                } else {
                    System.out.println("No special powers remaining!");
                    continue;
                }
            } 
            else if (action == 3) {
                defending = true;
                System.out.println(hero + " prepares to defend!");
            } 
            else {
                System.out.println("Invalid action!");
                continue;
            }

            doomHealth -= damage;

            if (damage > 0) {
                System.out.println("Damage dealt: " + damage);
            }

            if (doomHealth <= 0) {
                break;
            }

            int doomDamage = random.nextInt(21) + 10;

            if (defending) {
                doomDamage /= 2;
            }

            heroHealth -= doomDamage;

            System.out.println("Doctor Doom attacks!");
            System.out.println("Damage received: " + doomDamage);
        }

        System.out.println("\n================================");

        if (heroHealth > 0) {
            System.out.println("AVENGERS ASSEMBLE!");
            System.out.println(hero + " defeated Doctor Doom!");
            System.out.println("EARTH IS SAVED!");
        } else {
            System.out.println("DOCTOR DOOM WINS!");
            System.out.println("Earth has fallen!");
        }

        System.out.println("================================");

        sc.close();
    }
}
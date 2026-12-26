import java.util.Scanner;

public class Badminton {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== BADMINTON CHAMPIONSHIP ===");

        System.out.print("Enter Player 1 Name: ");
        String player1 = sc.nextLine();

        System.out.print("Enter Player 2 Name: ");
        String player2 = sc.nextLine();

        System.out.print("Enter Player 1 Score: ");
        int score1 = sc.nextInt();

        System.out.print("Enter Player 2 Score: ");
        int score2 = sc.nextInt();

        System.out.println("\n=== MATCH RESULTS ===");

        System.out.println(player1 + " Score: " + score1);
        System.out.println(player2 + " Score: " + score2);

        if (score1 > score2) {
            System.out.println("Winner: " + player1);
        } else if (score2 > score1) {
            System.out.println("Winner: " + player2);
        } else {
            System.out.println("Match is tied!");
        }

        System.out.println("Thank you for playing Badminton!");

        sc.close();
    }
}
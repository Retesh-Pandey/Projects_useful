import java.util.Scanner;

public class ChristmasBells {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of bell rings: ");
        int rings = sc.nextInt();

        System.out.println("\n🎄 Christmas Bells 🎄");

        for (int i = 1; i <= rings; i++) {
            System.out.println("Bell " + i + ": Ding Dong!");
        }

        System.out.println("\nMerry Christmas! 🎅");
        
        sc.close();
    }
}
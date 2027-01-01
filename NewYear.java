import java.util.Scanner;

public class NewYear {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.println("\n🎉 NEW YEAR CELEBRATION 🎉");
        System.out.println("Countdown begins...\n");

        for (int i = 5; i >= 1; i--) {
            System.out.println(i + "...");
            Thread.sleep(1000);
        }

        System.out.println("\n🎆🎇🎆🎇🎆🎇🎆");
        System.out.println("HAPPY NEW YEAR 2027!");
        System.out.println("🎆🎇🎆🎇🎆🎇🎆");

        System.out.println("\nDear " + name + ",");
        System.out.println("May this year bring you happiness!");
        System.out.println("Wishing you success and good health!");
        System.out.println("May all your dreams come true!");

        System.out.println("\n✨ New Year Resolutions ✨");
        System.out.println("1. Learn something new");
        System.out.println("2. Stay positive");
        System.out.println("3. Work hard");
        System.out.println("4. Achieve your goals");

        System.out.println("\n🎊 Cheers to 2027! 🎊");

        sc.close();
    }
}
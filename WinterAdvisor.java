import java.util.Scanner;

public class WinterAdvisor {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("====== WINTER SEASON ADVISOR ======");

        System.out.print("Enter your city: ");
        String city = sc.nextLine();

        System.out.print("Enter temperature in Celsius: ");
        double temp = sc.nextDouble();

        System.out.println("\nCity: " + city);
        System.out.println("Temperature: " + temp + "°C");

        if (temp <= 0) {
            System.out.println("Weather: Freezing Cold!");
            System.out.println("Clothing: Heavy jacket, gloves and woolen cap");
            System.out.println("Drink: Hot chocolate");
            System.out.println("Activity: Stay indoors and keep warm");

        } else if (temp <= 10) {
            System.out.println("Weather: Very Cold!");
            System.out.println("Clothing: Sweater, jacket and scarf");
            System.out.println("Drink: Hot coffee");
            System.out.println("Activity: Enjoy a warm blanket");

        } else if (temp <= 20) {
            System.out.println("Weather: Pleasant Winter!");
            System.out.println("Clothing: Hoodie or sweater");
            System.out.println("Drink: Hot tea");
            System.out.println("Activity: Enjoy winter sunshine");

        } else {
            System.out.println("Weather: Warm!");
            System.out.println("Clothing: Light cotton clothes");
            System.out.println("Drink: Fresh juice");
            System.out.println("Activity: Enjoy outdoor activities");
        }

        System.out.println("\nStay Warm! Happy Winter!");

        sc.close();
    }
}
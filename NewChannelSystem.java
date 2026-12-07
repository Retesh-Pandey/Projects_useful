import java.util.Scanner;

class Channel {
    String channelName;
    String category;
    int subscribers;

    Channel(String channelName, String category) {
        this.channelName = channelName;
        this.category = category;
        this.subscribers = 0;
    }

    void addSubscribers(int count) {
        subscribers += count;
    }

    void displayChannel() {
        System.out.println("\nChannel Details");
        System.out.println("Name: " + channelName);
        System.out.println("Category: " + category);
        System.out.println("Subscribers: " + subscribers);
    }
}

public class NewChannelSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Channel Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Channel Category: ");
        String category = sc.nextLine();

        Channel channel = new Channel(name, category);

        int choice;

        do {
            System.out.println("\n=== Channel Menu ===");
            System.out.println("1. Add Subscribers");
            System.out.println("2. View Channel");
            System.out.println("3. Exit");
            System.out.print("Choose: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter number of new subscribers: ");
                    int count = sc.nextInt();
                    channel.addSubscribers(count);
                    System.out.println("Subscribers added successfully!");
                    break;

                case 2:
                    channel.displayChannel();
                    break;

                case 3:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 3);

        sc.close();
    }
}
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("=== Welcome to StudyRacer ===");

        System.out.print("Enter your name: ");
        String playerName = input.nextLine();

        User user = new User(playerName);
        StudyTracker tracker = new StudyTracker();

        int choice = 0;

        while (choice != 4) {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Add Study Session");
            System.out.println("2. View Sessions");
            System.out.println("3. View Total Study Time");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter subject: ");
                    String subject = input.nextLine();

                    System.out.print("Minutes studied: ");
                    int minutes = input.nextInt();
                    input.nextLine();

                    StudySession session = new StudySession(subject, minutes);

                    tracker.addSession(session);
                    user.addXP(minutes);

                    System.out.println("Session added!");
                    System.out.println("You earned " + minutes + " XP!");

                    break;

                case 2:
                    tracker.displaySessions();
                    break;

                case 3:
                    System.out.println("Total Minutes Studied: " + tracker.getTotalMinutes());
                    System.out.println("Level: " + user.getLevel());
                    System.out.println("XP: " + user.getXP());
                    break;

                case 4:
                    System.out.println("Goodbye, " + user.getName() + "!");
                    break;

                default:
                    System.out.println("Invalid option.");

            }
        }

        input.close();
    }
}
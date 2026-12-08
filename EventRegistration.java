import java.util.ArrayList;
import java.util.Scanner;

class Participant {
    String registrationId;
    String name;
    String email;
    String eventName;

    Participant(String id, String name, String email, String event) {
        this.registrationId = id;
        this.name = name;
        this.email = email;
        this.eventName = event;
    }

    void displayDetails() {
        System.out.println("\nRegistration ID: " + registrationId);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Event: " + eventName);
        System.out.println("Status: Confirmed");
    }
}

public class EventRegistration {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Participant> participants = new ArrayList<>();
    static int idCounter = 101;

    static String[] events = {
        "Technical Fest",
        "Cultural Fest",
        "Dance Competition",
        "Singing Competition",
        "Sports Meet"
    };

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== EVENT REGISTRATION SYSTEM =====");
            System.out.println("1. View Available Events");
            System.out.println("2. Register Participant");
            System.out.println("3. View All Registrations");
            System.out.println("4. Search Registration");
            System.out.println("5. Cancel Registration");
            System.out.println("6. Exit");

            System.out.print("\nEnter your choice: ");

            while (!sc.hasNextInt()) {
                System.out.println("Enter a valid number!");
                sc.next();
                System.out.print("Enter your choice: ");
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    viewEvents();
                    break;

                case 2:
                    registerParticipant();
                    break;

                case 3:
                    viewRegistrations();
                    break;

                case 4:
                    searchRegistration();
                    break;

                case 5:
                    cancelRegistration();
                    break;

                case 6:
                    System.out.println("Thank you for using Event Registration System!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 6);

        sc.close();
    }

    static void viewEvents() {
        System.out.println("\n----- AVAILABLE EVENTS -----");

        for (int i = 0; i < events.length; i++) {
            System.out.println((i + 1) + ". " + events[i]);
        }
    }

    static void registerParticipant() {
        viewEvents();

        System.out.print("\nSelect Event (1-5): ");
        int eventChoice = sc.nextInt();
        sc.nextLine();

        if (eventChoice < 1 || eventChoice > events.length) {
            System.out.println("Invalid event selection!");
            return;
        }

        System.out.print("Enter Participant Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        String registrationId = "REG" + idCounter++;

        Participant p = new Participant(
            registrationId, name, email, events[eventChoice - 1]
        );

        participants.add(p);

        System.out.println("\n===== REGISTRATION SUCCESSFUL =====");
        p.displayDetails();
    }

    static void viewRegistrations() {
        System.out.println("\n----- ALL REGISTRATIONS -----");

        if (participants.isEmpty()) {
            System.out.println("No registrations found.");
            return;
        }

        for (Participant p : participants) {
            p.displayDetails();
        }
    }

    static void searchRegistration() {
        System.out.print("\nEnter Registration ID: ");
        String id = sc.nextLine();

        for (Participant p : participants) {
            if (p.registrationId.equalsIgnoreCase(id)) {
                System.out.println("\nRegistration Found!");
                p.displayDetails();
                return;
            }
        }

        System.out.println("Registration not found.");
    }

    static void cancelRegistration() {
        System.out.print("\nEnter Registration ID to Cancel: ");
        String id = sc.nextLine();

        for (Participant p : participants) {
            if (p.registrationId.equalsIgnoreCase(id)) {
                participants.remove(p);
                System.out.println("Registration cancelled successfully!");
                return;
            }
        }

        System.out.println("Registration not found.");
    }
}
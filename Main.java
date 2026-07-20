import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            Hotel hotel = new Hotel();

            int choice;

            do {

                System.out.println("\n========================================");
                System.out.println("      HOTEL RESERVATION SYSTEM");
                System.out.println("========================================");

                System.out.println("1. View Rooms");
                System.out.println("2. Book Room");
                System.out.println("3. Cancel Reservation");
                System.out.println("4. View Booked Rooms");
                System.out.println("5. Exit");

                System.out.print("Enter Choice : ");

                choice = sc.nextInt();

                switch (choice) {

                    case 1 -> hotel.displayRooms();

                    case 2 -> {
                        System.out.print("Enter Room Number : ");
                        int room = sc.nextInt();
                        hotel.bookRoom(room);
                    }

                    case 3 -> {
                        System.out.print("Enter Room Number : ");
                        int cancel = sc.nextInt();
                        hotel.cancelRoom(cancel);
                    }

                    case 4 -> hotel.bookedRooms();

                    case 5 -> System.out.println("Thank you for using Hotel Reservation System.");

                    default -> System.out.println("Invalid Choice.");
                }

            } while (choice != 5);
        }
    }
}
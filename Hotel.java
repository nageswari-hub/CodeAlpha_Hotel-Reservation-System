import java.util.ArrayList;

public class Hotel {

    private final ArrayList<Room> rooms;

    public Hotel() {

        rooms = new ArrayList<>();

        rooms.add(new Room(101, "Standard", 1500));
        rooms.add(new Room(102, "Standard", 1500));
        rooms.add(new Room(201, "Deluxe", 2500));
        rooms.add(new Room(202, "Deluxe", 2500));
        rooms.add(new Room(301, "Suite", 4500));
    }

    public void displayRooms() {

        System.out.println("\n-------------------------------");
        System.out.printf("%-10s %-12s %-10s %-10s\n",
                "Room No",
                "Type",
                "Price",
                "Status");
        System.out.println("-----------------------------------------------");

        for (Room r : rooms) {
            System.out.println(r);
        }
    }

    public void bookRoom(int roomNumber) {

        for (Room r : rooms) {

            if (r.getRoomNumber() == roomNumber) {

                if (!r.isBooked()) {

                    r.bookRoom();

                    System.out.println("\nRoom Booked Successfully.");

                    System.out.println("Booking Details");

                    System.out.println("----------------");

                    System.out.println("Room Number : " + r.getRoomNumber());
                    System.out.println("Room Type   : " + r.getRoomType());
                    System.out.println("Amount      : " + r.getPrice());

                    System.out.println("\nProcessing Payment...");
                    System.out.println("Payment Successful.");

                } else {

                    System.out.println("Room is already booked.");

                }

                return;
            }
        }

        System.out.println("Room not found.");
    }

    public void cancelRoom(int roomNumber) {

        for (Room r : rooms) {

            if (r.getRoomNumber() == roomNumber) {

                if (r.isBooked()) {

                    r.cancelRoom();

                    System.out.println("Reservation Cancelled.");

                } else {

                    System.out.println("Room is not booked.");

                }

                return;
            }
        }

        System.out.println("Room not found.");
    }

    public void bookedRooms() {

        boolean found = false;

        System.out.println("\nBooked Rooms");

        System.out.println("-----------------------------------------");

        for (Room r : rooms) {

            if (r.isBooked()) {

                System.out.println(r);

                found = true;

            }

        }

        if (!found)

            System.out.println("No Bookings Found.");

    }

}
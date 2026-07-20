public class Room {

    private final int roomNumber;
    private final  String roomType;
    private final double price;
    private boolean booked;

    public Room(int roomNumber, String roomType, double price) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.price = price;
        this.booked = false;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getRoomType() {
        return roomType;
    }

    public double getPrice() {
        return price;
    }

    public boolean isBooked() {
        return booked;
    }

    public void bookRoom() {
        booked = true;
    }

    public void cancelRoom() {
        booked = false;
    }

    @Override
    public String toString() {
        return String.format("%-10d %-12s %-10.2f %-10s",
                roomNumber,
                roomType,
                price,
                booked ? "Booked" : "Available");
    }
}
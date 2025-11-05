import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        BookingManager manager = new BookingManager();

        manager.addRoom("R1", "Ocean View");
        manager.addRoom("R2", "Mountain View");

        LocalDateTime start = LocalDateTime.now().plusHours(1);
        LocalDateTime end = start.plusHours(2);

        System.out.println(manager.bookRoom("user123", "R1", start, end));
        System.out.println(manager.viewAvailableRooms(start, end));
        System.out.println(manager.listUserBookings("user123"));
    }
}

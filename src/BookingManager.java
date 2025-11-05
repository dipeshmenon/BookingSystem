import java.time.LocalDateTime;
import java.util.*;

public class BookingManager {
    Map<String, Room> rooms = new HashMap<>();
    Map<String, List<Booking>> bookingsByRoom = new HashMap<>();
    Map<String, List<Booking>> bookingsByUser = new HashMap<>();

    public void addRoom(String roomId, String name) {
        if (rooms.containsKey(roomId)) {
            System.out.println("Room already exists.");
            return;
        }
        rooms.put(roomId, new Room(roomId, name));
        bookingsByRoom.put(roomId, new ArrayList<>());
    }

    public List<String> viewAvailableRooms(LocalDateTime start, LocalDateTime end) {
        List<String> availableRooms = new ArrayList<>();
        for (String roomId : rooms.keySet()) {
            if (isRoomAvailable(roomId, start, end)) {
                availableRooms.add(roomId);
            }
        }
        return availableRooms;
    }

    private boolean isRoomAvailable(String roomId, LocalDateTime start, LocalDateTime end) {
        for (Booking booking : bookingsByRoom.get(roomId)) {
            if (booking.startTime.isBefore(end) && booking.endTime.isAfter(start)) {
                return false;
            }
        }
        return true;
    }

    public String bookRoom(String userId, String roomId, LocalDateTime start, LocalDateTime end) {
        if (!rooms.containsKey(roomId)) return "Invalid room ID.";
        if (start.isBefore(LocalDateTime.now())) return "Cannot book past time slot.";
        if (!isRoomAvailable(roomId, start, end)) return "Room is already booked.";

        String bookingId = UUID.randomUUID().toString();
        Booking booking = new Booking(bookingId, userId, roomId, start, end);
        bookingsByRoom.get(roomId).add(booking);
        bookingsByUser.computeIfAbsent(userId, k -> new ArrayList<>()).add(booking);
        return "Booking successful. ID: " + bookingId;
    }

    public String cancelBooking(String bookingId) {
        for (List<Booking> roomBookings : bookingsByRoom.values()) {
            Iterator<Booking> iterator = roomBookings.iterator();
            while (iterator.hasNext()) {
                Booking booking = iterator.next();
                if (booking.bookingId.equals(bookingId)) {
                    iterator.remove();
                    bookingsByUser.get(booking.userId).remove(booking);
                    return "Booking cancelled.";
                }
            }
        }
        return "Booking ID not found.";
    }

    public List<Booking> listUserBookings(String userId) {
        return bookingsByUser.getOrDefault(userId, Collections.emptyList());
    }
}

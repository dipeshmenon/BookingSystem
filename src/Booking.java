import java.time.LocalDateTime;

public class Booking {
    String bookingId;
    String userId;
    String roomId;
    LocalDateTime startTime;
    LocalDateTime endTime;

    public Booking(String bookingId, String userId, String roomId, LocalDateTime startTime, LocalDateTime endTime) {
        this.bookingId = bookingId;
        this.userId = userId;
        this.roomId = roomId;
        this.startTime = startTime;
        this.endTime = endTime;
    }
}

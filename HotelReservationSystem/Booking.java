
import java.time.LocalDate;

public class Booking {
    private int bookingId;
    private String customerName;
    private String phone;
    private int roomNumber;
    private int days;
    private double totalAmount;
    private LocalDate bookingDate;

    public Booking(int bookingId, String customerName, String phone,
                   int roomNumber, int days, double totalAmount) {
        this.bookingId = bookingId;
        this.customerName = customerName;
        this.phone = phone;
        this.roomNumber = roomNumber;
        this.days = days;
        this.totalAmount = totalAmount;
        this.bookingDate = LocalDate.now();
    }

    public int getBookingId() {
        return bookingId;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public int getDays() {
        return days;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public String toFileString() {
        return bookingId + "|" + customerName + "|" + phone + "|"
                + roomNumber + "|" + days + "|" + totalAmount
                + "|" + bookingDate;
    }

    public static Booking fromFileString(String line) {
        String[] data = line.split("\\|");
        Booking booking = new Booking(
                Integer.parseInt(data[0]),
                data[1],
                data[2],
                Integer.parseInt(data[3]),
                Integer.parseInt(data[4]),
                Double.parseDouble(data[5])
        );
        booking.bookingDate = LocalDate.parse(data[6]);
        return booking;
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ticketbookingsystem;

public class Booking {
    private String bookingId;
    private String customerName;
    private String eventId;
    private String eventTitle;
    private String seatNumber;
    private double totalPrice;
    private BookingStatus status;

    public Booking(String bookingId, String customerName, String eventId, String eventTitle, String seatNumber, double totalPrice) {
        this.bookingId = bookingId;
        this.customerName = customerName;
        this.eventId = eventId;
        this.eventTitle = eventTitle;
        this.seatNumber = seatNumber;
        this.totalPrice = totalPrice;
        this.status = BookingStatus.PENDING;
    }

    public String getBookingId() {
        return bookingId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getEventId() {
        return eventId;
    }

    public String getEventTitle() {
        return eventTitle;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public void setStatus(BookingStatus status) {
        this.status = status;
    }

    public String toFileString() {
        return bookingId + "," + customerName + "," + eventId + "," + eventTitle + "," + seatNumber + "," + totalPrice + "," + status;
    }

    @Override
    public String toString() {
        return "Booking ID: " + bookingId +
               ", Customer: " + customerName +
               ", Event: " + eventTitle +
               ", Seat: " + seatNumber +
               ", Price: $" + totalPrice +
               ", Status: " + status;
    }
}
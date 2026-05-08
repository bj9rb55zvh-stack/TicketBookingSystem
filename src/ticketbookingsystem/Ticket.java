/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ticketbookingsystem;

public class Ticket {
    private String ticketId;
    private String bookingId;
    private String eventTitle;
    private String customerName;
    private String seatNumber;

    public Ticket(String ticketId, String bookingId, String eventTitle, String customerName, String seatNumber) {
        this.ticketId = ticketId;
        this.bookingId = bookingId;
        this.eventTitle = eventTitle;
        this.customerName = customerName;
        this.seatNumber = seatNumber;
    }

    public String getTicketId() {
        return ticketId;
    }

    public String getBookingId() {
        return bookingId;
    }

    public String getEventTitle() {
        return eventTitle;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public String toFileString() {
        return ticketId + "," + bookingId + "," + eventTitle + "," + customerName + "," + seatNumber;
    }

    public String generateTicketInfo() {
        return "Ticket ID: " + ticketId +
               ", Booking ID: " + bookingId +
               ", Event: " + eventTitle +
               ", Customer: " + customerName +
               ", Seat: " + seatNumber;
    }

    @Override
    public String toString() {
        return generateTicketInfo();
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ticketbookingsystem;

public class Seat {
    private String seatNumber;
    private boolean booked;
    private String bookedBy;

    public Seat(String seatNumber) {
        this.seatNumber = seatNumber;
        this.booked = false;
        this.bookedBy = "";
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public boolean isBooked() {
        return booked;
    }

    public String getBookedBy() {
        return bookedBy;
    }

    public boolean book(String customerName) {
        if (!booked) {
            booked = true;
            bookedBy = customerName;
            return true;
        }
        return false;
    }

    public void cancel() {
        booked = false;
        bookedBy = "";
    }

    @Override
    public String toString() {
        return seatNumber + " - " + (booked ? "Booked by " + bookedBy : "Available");
    }
}

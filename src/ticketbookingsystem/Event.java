/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ticketbookingsystem;

import java.util.ArrayList;

public class Event implements Bookable {
    private String eventId;
    private String title;
    private String date;
    private String venue;
    private double price;
    private ArrayList<Seat> seats;

    public Event(String eventId, String title, String date, String venue, double price, int seatCount) {
        this.eventId = eventId;
        this.title = title;
        this.date = date;
        this.venue = venue;
        this.price = price;
        this.seats = new ArrayList<>();

        for (int i = 1; i <= seatCount; i++) {
            seats.add(new Seat("S" + i));
        }
    }

    public String getEventId() {
        return eventId;
    }

    public String getTitle() {
        return title;
    }

    public String getDate() {
        return date;
    }

    public String getVenue() {
        return venue;
    }

    public double getPrice() {
        return price;
    }

    public ArrayList<Seat> getSeats() {
        return seats;
    }

    public int getSeatCount() {
        return seats.size();
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Seat findSeat(String seatNumber) {
        for (Seat seat : seats) {
            if (seat.getSeatNumber().equalsIgnoreCase(seatNumber)) {
                return seat;
            }
        }
        return null;
    }

    @Override
    public boolean bookSeat(String seatNumber, String customerName) {
        Seat seat = findSeat(seatNumber);
        if (seat != null) {
            return seat.book(customerName);
        }
        return false;
    }

    @Override
    public boolean cancelSeat(String seatNumber) {
        Seat seat = findSeat(seatNumber);
        if (seat != null && seat.isBooked()) {
            seat.cancel();
            return true;
        }
        return false;
    }

    public void displaySeatStatus() {
        for (Seat seat : seats) {
            System.out.println(seat);
        }
    }

    public String toFileString() {
        return eventId + "," + title + "," + date + "," + venue + "," + price + "," + getSeatCount();
    }

    @Override
    public String toString() {
        return eventId + " | " + title + " | " + date + " | " + venue + " | $" + price;
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ticketbookingsystem;

import java.util.ArrayList;
import java.util.UUID;

public class TicketBookingSystem {
    private EventManager eventManager;
    private ArrayList<Booking> bookings;
    private ArrayList<Ticket> tickets;
    private ArrayList<Payment> payments;

    public TicketBookingSystem() {
        eventManager = new EventManager();
        bookings = new ArrayList<>();
        tickets = new ArrayList<>();
        payments = new ArrayList<>();
    }

    public void addSampleData() {
        if (eventManager.getAllEvents().isEmpty()) {
            eventManager.addEvent(new Event("E101", "Avengers Movie", "2026-05-01", "Cinema Hall A", 20.0, 5));
            eventManager.addEvent(new Event("E102", "Taylor Concert", "2026-05-10", "Stadium", 120.0, 5));
            eventManager.addEvent(new Event("E103", "Comedy Show", "2026-05-20", "Town Hall", 45.0, 5));
        }
    }

    public void loadData() {
        ArrayList<Event> loadedEvents = FileManager.loadEvents("events.txt");
        if (!loadedEvents.isEmpty()) {
            for (Event event : loadedEvents) {
                eventManager.addEvent(event);
            }
        }

        bookings = FileManager.loadBookings("bookings.txt");
        tickets = FileManager.loadTickets("tickets.txt");

        applyBookingsToSeats();
    }

    public void saveData() {
        FileManager.saveEvents("events.txt", eventManager.getAllEvents());
        FileManager.saveBookings("bookings.txt", bookings);
        FileManager.saveTickets("tickets.txt", tickets);
    }

    private void applyBookingsToSeats() {
        for (Booking booking : bookings) {
            if (booking.getStatus() == BookingStatus.CONFIRMED) {
                Event event = eventManager.findEventById(booking.getEventId());
                if (event != null) {
                    event.bookSeat(booking.getSeatNumber(), booking.getCustomerName());
                }
            }
        }
    }

    public void showEvents() {
        System.out.println("\n===== Event List =====");
        eventManager.showAllEvents();
    }

    public Event showEventDetails(String eventId) {
        Event event = eventManager.findEventById(eventId);
        if (event != null) {
            System.out.println("\n===== Event Details =====");
            System.out.println(event);
            event.displaySeatStatus();
            return event;
        }
        System.out.println("Event not found.");
        return null;
    }

    public boolean makeBooking(String customerName, String eventId, String seatNumber, String paymentMethod) {
        if (customerName == null || customerName.trim().isEmpty()) {
            System.out.println("Invalid customer name.");
            return false;
        }

        Event event = eventManager.findEventById(eventId);
        if (event == null) {
            System.out.println("Event not found.");
            return false;
        }

        if (!event.bookSeat(seatNumber, customerName)) {
            System.out.println("Seat is unavailable or invalid.");
            return false;
        }

        String bookingId = UUID.randomUUID().toString().substring(0, 8);
        Booking booking = new Booking(
                bookingId,
                customerName,
                event.getEventId(),
                event.getTitle(),
                seatNumber,
                event.getPrice()
        );

        Payment payment = new Payment(
                UUID.randomUUID().toString().substring(0, 8),
                event.getPrice(),
                paymentMethod
        );

        if (payment.processPayment()) {
            booking.setStatus(BookingStatus.CONFIRMED);

            Ticket ticket = new Ticket(
                    UUID.randomUUID().toString().substring(0, 8),
                    bookingId,
                    event.getTitle(),
                    customerName,
                    seatNumber
            );

            bookings.add(booking);
            payments.add(payment);
            tickets.add(ticket);

            System.out.println("Booking successful.");
            System.out.println(booking);
            System.out.println(payment);
            System.out.println(ticket);

            saveData();
            return true;
        }

        booking.setStatus(BookingStatus.CANCELLED);
        System.out.println("Payment failed.");
        return false;
    }

    public boolean cancelBooking(String bookingId) {
        for (Booking booking : bookings) {
            if (booking.getBookingId().equalsIgnoreCase(bookingId)) {
                if (booking.getStatus() == BookingStatus.CANCELLED) {
                    System.out.println("This booking is already cancelled.");
                    return false;
                }

                Event event = eventManager.findEventById(booking.getEventId());
                if (event != null) {
                    event.cancelSeat(booking.getSeatNumber());
                }

                booking.setStatus(BookingStatus.CANCELLED);
                removeTicketByBookingId(bookingId);

                System.out.println("Booking cancelled successfully.");
                saveData();
                return true;
            }
        }

        System.out.println("Booking ID not found.");
        return false;
    }

    private void removeTicketByBookingId(String bookingId) {
        Ticket ticketToRemove = null;

        for (Ticket ticket : tickets) {
            if (ticket.getBookingId().equalsIgnoreCase(bookingId)) {
                ticketToRemove = ticket;
                break;
            }
        }

        if (ticketToRemove != null) {
            tickets.remove(ticketToRemove);
        }
    }

    public void viewBookings() {
        System.out.println("\n===== Booking List =====");
        if (bookings.isEmpty()) {
            System.out.println("No bookings available.");
            return;
        }

        for (Booking booking : bookings) {
            System.out.println(booking);
        }
    }

    public void viewTickets() {
        System.out.println("\n===== Ticket List =====");
        if (tickets.isEmpty()) {
            System.out.println("No tickets available.");
            return;
        }

        for (Ticket ticket : tickets) {
            System.out.println(ticket);
        }
    }

    public void addEvent(String eventId, String title, String date, String venue, double price, int seatCount) {
        if (eventManager.findEventById(eventId) != null) {
            System.out.println("Event ID already exists.");
            return;
        }

        eventManager.addEvent(new Event(eventId, title, date, venue, price, seatCount));
        System.out.println("Event added successfully.");
        saveData();
    }

    public void removeEvent(String eventId) {
        if (eventManager.removeEvent(eventId)) {
            System.out.println("Event removed successfully.");
            saveData();
        } else {
            System.out.println("Event not found.");
        }
    }

    public void updateEventPrice(String eventId, double newPrice) {
        if (eventManager.updateEventPrice(eventId, newPrice)) {
            System.out.println("Event price updated successfully.");
            saveData();
        } else {
            System.out.println("Event not found.");
        }
    }
}

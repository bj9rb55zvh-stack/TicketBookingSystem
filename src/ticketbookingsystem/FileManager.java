/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ticketbookingsystem;

import java.io.*;
import java.util.ArrayList;

public class FileManager {

    public static void saveEvents(String filename, ArrayList<Event> events) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            for (Event event : events) {
                writer.println(event.toFileString());
            }
        } catch (IOException e) {
            System.out.println("Error saving events: " + e.getMessage());
        }
    }

    public static ArrayList<Event> loadEvents(String filename) {
        ArrayList<Event> events = new ArrayList<>();
        File file = new File(filename);

        if (!file.exists()) {
            return events;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 6) {
                    events.add(new Event(
                            parts[0],
                            parts[1],
                            parts[2],
                            parts[3],
                            Double.parseDouble(parts[4]),
                            Integer.parseInt(parts[5])
                    ));
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading events: " + e.getMessage());
        }

        return events;
    }

    public static void saveBookings(String filename, ArrayList<Booking> bookings) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            for (Booking booking : bookings) {
                writer.println(booking.toFileString());
            }
        } catch (IOException e) {
            System.out.println("Error saving bookings: " + e.getMessage());
        }
    }

    public static ArrayList<Booking> loadBookings(String filename) {
        ArrayList<Booking> bookings = new ArrayList<>();
        File file = new File(filename);

        if (!file.exists()) {
            return bookings;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 7) {
                    Booking booking = new Booking(
                            parts[0],
                            parts[1],
                            parts[2],
                            parts[3],
                            parts[4],
                            Double.parseDouble(parts[5])
                    );
                    booking.setStatus(BookingStatus.valueOf(parts[6]));
                    bookings.add(booking);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading bookings: " + e.getMessage());
        }

        return bookings;
    }

    public static void saveTickets(String filename, ArrayList<Ticket> tickets) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            for (Ticket ticket : tickets) {
                writer.println(ticket.toFileString());
            }
        } catch (IOException e) {
            System.out.println("Error saving tickets: " + e.getMessage());
        }
    }

    public static ArrayList<Ticket> loadTickets(String filename) {
        ArrayList<Ticket> tickets = new ArrayList<>();
        File file = new File(filename);

        if (!file.exists()) {
            return tickets;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 5) {
                    tickets.add(new Ticket(
                            parts[0],
                            parts[1],
                            parts[2],
                            parts[3],
                            parts[4]
                    ));
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading tickets: " + e.getMessage());
        }

        return tickets;
    }
}

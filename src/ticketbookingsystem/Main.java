/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ticketbookingsystem;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TicketBookingSystem system = new TicketBookingSystem();

        system.loadData();
        system.addSampleData();
        system.saveData();

        int mainChoice;

        do {
            System.out.println("\n===== Ticket Booking System =====");
            System.out.println("1. Customer Menu");
            System.out.println("2. Admin Menu");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            mainChoice = Integer.parseInt(sc.nextLine());

            switch (mainChoice) {
                case 1:
                    customerMenu(sc, system);
                    break;
                case 2:
                    adminMenu(sc, system);
                    break;
                case 0:
                    system.saveData();
                    System.out.println("Exiting system...");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (mainChoice != 0);

        sc.close();
    }

    private static void customerMenu(Scanner sc, TicketBookingSystem system) {
        int choice;

        do {
            System.out.println("\n===== Customer Menu =====");
            System.out.println("1. View Events");
            System.out.println("2. View Event Details");
            System.out.println("3. Make Booking");
            System.out.println("4. Cancel Booking");
            System.out.println("5. View Bookings");
            System.out.println("6. View Tickets");
            System.out.println("0. Back");
            System.out.print("Enter choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    system.showEvents();
                    break;
                case 2:
                    System.out.print("Enter Event ID: ");
                    String eventId = sc.nextLine();
                    system.showEventDetails(eventId);
                    break;
                case 3:
                    System.out.print("Enter Customer Name: ");
                    String customerName = sc.nextLine();
                    System.out.print("Enter Event ID: ");
                    String bookEventId = sc.nextLine();
                    System.out.print("Enter Seat Number (e.g. S1): ");
                    String seatNumber = sc.nextLine();
                    System.out.print("Enter Payment Method: ");
                    String paymentMethod = sc.nextLine();
                    system.makeBooking(customerName, bookEventId, seatNumber, paymentMethod);
                    break;
                case 4:
                    System.out.print("Enter Booking ID: ");
                    String bookingId = sc.nextLine();
                    system.cancelBooking(bookingId);
                    break;
                case 5:
                    system.viewBookings();
                    break;
                case 6:
                    system.viewTickets();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 0);
    }

    private static void adminMenu(Scanner sc, TicketBookingSystem system) {
        int choice;

        do {
            System.out.println("\n===== Admin Menu =====");
            System.out.println("1. View Events");
            System.out.println("2. Add Event");
            System.out.println("3. Remove Event");
            System.out.println("4. Update Event Price");
            System.out.println("0. Back");
            System.out.print("Enter choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    system.showEvents();
                    break;
                case 2:
                    System.out.print("Enter Event ID: ");
                    String eventId = sc.nextLine();
                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Date: ");
                    String date = sc.nextLine();
                    System.out.print("Enter Venue: ");
                    String venue = sc.nextLine();
                    System.out.print("Enter Price: ");
                    double price = Double.parseDouble(sc.nextLine());
                    System.out.print("Enter Seat Count: ");
                    int seatCount = Integer.parseInt(sc.nextLine());
                    system.addEvent(eventId, title, date, venue, price, seatCount);
                    break;
                case 3:
                    System.out.print("Enter Event ID: ");
                    String removeId = sc.nextLine();
                    system.removeEvent(removeId);
                    break;
                case 4:
                    System.out.print("Enter Event ID: ");
                    String updateId = sc.nextLine();
                    System.out.print("Enter New Price: ");
                    double newPrice = Double.parseDouble(sc.nextLine());
                    system.updateEventPrice(updateId, newPrice);
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 0);
    }
}

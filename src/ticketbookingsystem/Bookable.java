/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ticketbookingsystem;

public interface Bookable {
    boolean bookSeat(String seatNumber, String customerName);
    boolean cancelSeat(String seatNumber);
}

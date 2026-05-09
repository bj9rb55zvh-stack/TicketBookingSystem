package service;

import dao.BookingDAO;
import javax.swing.table.DefaultTableModel;

public class BookingService {

    private BookingDAO bookingDAO;

    public BookingService() {
        bookingDAO = new BookingDAO();
    }

    public void addBooking(String customerName, int eventId) {
        bookingDAO.addBooking(customerName, eventId);
    }

    public String getAllBookings() {
        return bookingDAO.getAllBookings();
    }

    public void cancelBooking(int bookingId) {
        bookingDAO.cancelBooking(bookingId);
    }

    public String getTickets() {
        return bookingDAO.getTickets();
    }
    
    public DefaultTableModel getBookingTableModel() {
    return bookingDAO.getBookingTableModel();
}
}
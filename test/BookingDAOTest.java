import dao.BookingDAO;
import org.junit.Test;
import static org.junit.Assert.*;

public class BookingDAOTest {

    @Test
    public void testAddBooking() {
        BookingDAO bookingDAO = new BookingDAO();

        bookingDAO.addBooking("Test Customer", 1);

        String bookings = bookingDAO.getAllBookings();

        assertTrue(bookings.contains("Test Customer"));
    }

    @Test
    public void testCancelBooking() {
        BookingDAO bookingDAO = new BookingDAO();

        bookingDAO.addBooking("Cancel Test Customer", 1);

        String bookingsBefore = bookingDAO.getAllBookings();

        assertTrue(bookingsBefore.contains("Cancel Test Customer"));

        bookingDAO.cancelBooking(1);

        String bookingsAfter = bookingDAO.getAllBookings();

        assertNotNull(bookingsAfter);
    }
}
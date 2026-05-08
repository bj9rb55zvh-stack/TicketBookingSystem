package dao;

import database.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class BookingDAO {

    public void addBooking(String customerName, int eventId) {
        String sql = "INSERT INTO BOOKINGS (CUSTOMER_NAME, EVENT_ID, STATUS) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, customerName);
            pstmt.setInt(2, eventId);
            pstmt.setString(3, "CONFIRMED");
            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public String getAllBookings() {
    StringBuilder result = new StringBuilder();

    String sql = "SELECT * FROM BOOKINGS";

    try (Connection conn = DBConnection.getConnection();
         java.sql.Statement stmt = conn.createStatement();
         java.sql.ResultSet rs = stmt.executeQuery(sql)) {

        while (rs.next()) {
            result.append("Booking ID: ")
                  .append(rs.getInt("ID"))
                  .append("\nCustomer: ")
                  .append(rs.getString("CUSTOMER_NAME"))
                  .append("\nEvent ID: ")
                  .append(rs.getInt("EVENT_ID"))
                  .append("\nStatus: ")
                  .append(rs.getString("STATUS"))
                  .append("\n-------------------\n");
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    if (result.length() == 0) {
        return "No bookings found.";
    }

    return result.toString();
}
    public void cancelBooking(int bookingId) {
    String sql = "UPDATE BOOKINGS SET STATUS = ? WHERE ID = ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setString(1, "CANCELLED");
        pstmt.setInt(2, bookingId);
        pstmt.executeUpdate();

    } catch (SQLException e) {
        e.printStackTrace();
    }
}
    public String getTickets() {
    StringBuilder result = new StringBuilder();

    String sql = """
        SELECT B.ID, B.CUSTOMER_NAME, E.NAME
        FROM BOOKINGS B
        JOIN EVENTS E ON B.EVENT_ID = E.ID
        WHERE B.STATUS = 'CONFIRMED'
    """;

    try (Connection conn = DBConnection.getConnection();
         java.sql.Statement stmt = conn.createStatement();
         java.sql.ResultSet rs = stmt.executeQuery(sql)) {

        while (rs.next()) {

            result.append("Ticket ID: ")
                  .append(rs.getInt("ID"))
                  .append("\nCustomer: ")
                  .append(rs.getString("CUSTOMER_NAME"))
                  .append("\nEvent: ")
                  .append(rs.getString("NAME"))
                  .append("\n-------------------\n");
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    if (result.length() == 0) {
        return "No tickets found.";
    }

    return result.toString();
}
}
package dao;

import database.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;
import java.sql.Statement;
import java.sql.ResultSet;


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
public boolean cancelBooking(int bookingId) {
    String sql = "UPDATE BOOKINGS SET STATUS = ? WHERE ID = ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setString(1, "CANCELLED");
        pstmt.setInt(2, bookingId);

        int rowsUpdated = pstmt.executeUpdate();

        return rowsUpdated > 0;

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return false;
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
    public DefaultTableModel getBookingTableModel() {
    DefaultTableModel model = new DefaultTableModel(
        new String[]{"ID", "Customer Name", "Event ID", "Status"}, 0
    );

    String sql = "SELECT * FROM BOOKINGS";

    try (Connection conn = DBConnection.getConnection();
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery(sql)) {

        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getInt("ID"),
                rs.getString("CUSTOMER_NAME"),
                rs.getInt("EVENT_ID"),
                rs.getString("STATUS")
            });
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return model;
}
    public String generateReport() {
    String report = "Ticket Booking Report\n\n";

    try (Connection conn = DBConnection.getConnection();
         java.sql.Statement stmt = conn.createStatement()) {

        java.sql.ResultSet rs1 = stmt.executeQuery("SELECT COUNT(*) FROM EVENTS");
        if (rs1.next()) {
            report += "Total Events: " + rs1.getInt(1) + "\n";
        }

        java.sql.ResultSet rs2 = stmt.executeQuery("SELECT COUNT(*) FROM BOOKINGS");
        if (rs2.next()) {
            report += "Total Bookings: " + rs2.getInt(1) + "\n";
        }

        java.sql.ResultSet rs3 = stmt.executeQuery("SELECT COUNT(*) FROM BOOKINGS WHERE STATUS = 'CONFIRMED'");
        if (rs3.next()) {
            report += "Confirmed Bookings: " + rs3.getInt(1) + "\n";
        }

        java.sql.ResultSet rs4 = stmt.executeQuery("SELECT COUNT(*) FROM BOOKINGS WHERE STATUS = 'CANCELLED'");
        if (rs4.next()) {
            report += "Cancelled Bookings: " + rs4.getInt(1) + "\n";
        }

    } catch (SQLException e) {
        e.printStackTrace();
        return "Report could not be generated.";
    }

    return report;
}
}
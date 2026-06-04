package dao;

import database.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.table.DefaultTableModel;

public class EventDAO {

  public void addEvent(String name, String location, double price) {
    String sql = "INSERT INTO EVENTS (NAME, LOCATION, PRICE) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, name);
            pstmt.setString(2, location);
            pstmt.setDouble(3, price);
            pstmt.executeUpdate();
            
            

        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        
        
    }
    public String getAllEvents() {
    StringBuilder result = new StringBuilder();
    String sql = "SELECT * FROM EVENTS";

    try (Connection conn = DBConnection.getConnection();
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery(sql)) {

        while (rs.next()) {
            result.append("ID: ").append(rs.getInt("ID"))
                  .append("\nName: ").append(rs.getString("NAME"))
                  .append("\nLocation: ").append(rs.getString("LOCATION"))
                  .append("\nPrice: $").append(rs.getDouble("PRICE"))
                  .append("\n--------------------\n");
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    if (result.length() == 0) {
        return "No events found.";
    }

    return result.toString();
}
    public void removeEvent(int id) {
    String sql = "DELETE FROM EVENTS WHERE ID = ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setInt(1, id);
        pstmt.executeUpdate();

    } catch (SQLException e) {
        e.printStackTrace();
    }
}
    public void updateEventPrice(int id, double newPrice) {
    String sql = "UPDATE EVENTS SET PRICE = ? WHERE ID = ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setDouble(1, newPrice);
        pstmt.setInt(2, id);
        pstmt.executeUpdate();

    } catch (SQLException e) {
        e.printStackTrace();
        
    }
}
    public DefaultTableModel getEventTableModel() {
    DefaultTableModel model = new DefaultTableModel(
       new String[]{"ID", "Name",}, 0
    );

    String sql = "SELECT * FROM EVENTS";

    try (Connection conn = DBConnection.getConnection();
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery(sql)) {

        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getInt("ID"),
                rs.getString("NAME"),
               
               
            });
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return model;
}
    
    public String getEventDetails(int id) {
    String sql = "SELECT * FROM EVENTS WHERE ID = ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setInt(1, id);

        try (ResultSet rs = pstmt.executeQuery()) {
            if (rs.next()) {
                return "ID: " + rs.getInt("ID") +
                       "\nName: " + rs.getString("NAME") +
                       "\nLocation: " + rs.getString("LOCATION") +
                       "\nPrice: $" + rs.getDouble("PRICE");
                     
                
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return "Event not found.";
}
}
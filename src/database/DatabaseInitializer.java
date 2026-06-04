package database;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseInitializer {

    public static void initializeDatabase() {
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            try {
                stmt.executeUpdate(
                    "CREATE TABLE EVENTS (" +
                    "ID INT PRIMARY KEY GENERATED ALWAYS AS IDENTITY, " +
                    "NAME VARCHAR(100), " +
                    "LOCATION VARCHAR(100), " +
                    "PRICE DOUBLE)"
                  
                );
            } catch (SQLException e) {
                
            }

            try {
                stmt.executeUpdate(
                    "CREATE TABLE BOOKINGS (" +
                    "ID INT PRIMARY KEY GENERATED ALWAYS AS IDENTITY, " +
                    "CUSTOMER_NAME VARCHAR(100), " +
                    "EVENT_ID INT, " +
                    "STATUS VARCHAR(30))"
                );
            } catch (SQLException e) {
                
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
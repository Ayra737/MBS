package moviebooking;

import java.sql.*;

public class Config {

    public static Connection connectDB() {
        Connection con = null;
        try {
            Class.forName("org.sqlite.JDBC");
            con = DriverManager.getConnection("jdbc:sqlite:moviebooking.db");
            System.out.println("Database connected successfully.");
        } catch (Exception e) {
            System.out.println("Database connection failed: " + e.getMessage());
        }
        return con;
    }

    public void createTables() {
        String[] tables = {
            "CREATE TABLE IF NOT EXISTS tbl_user (" +
                "ID INTEGER PRIMARY KEY AUTOINCREMENT," +
                "Name TEXT, Email TEXT, Cnumber TEXT," +
                "Role TEXT, Status TEXT, Password TEXT)",
            "CREATE TABLE IF NOT EXISTS tbl_movies (" +
                "movie_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "title TEXT, genre TEXT, duration TEXT," +
                "show_time TEXT, theater TEXT, status TEXT)",
            "CREATE TABLE IF NOT EXISTS tbl_bookings (" +
                "booking_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "user_id INTEGER, movie_id INTEGER, seats INTEGER, status TEXT," +
                "FOREIGN KEY (user_id) REFERENCES tbl_user(ID)," +
                "FOREIGN KEY (movie_id) REFERENCES tbl_movies(movie_id))",
            "CREATE TABLE IF NOT EXISTS tbl_payments (" +
                "payment_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "booking_id INTEGER, user_id INTEGER, total_amount REAL," +
                "method TEXT, payment_status TEXT, payment_date TEXT)",
            "CREATE TABLE IF NOT EXISTS tbl_transactions (" +
                "transaction_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "payment_id INTEGER, trans_amount REAL, trans_method TEXT," +
                "trans_date TEXT, trans_reference TEXT)"
        };

        try (Connection con = connectDB(); Statement stmt = con.createStatement()) {
            for (String sql : tables) {
                stmt.execute(sql);
            }
            System.out.println("Tables created successfully.");
        } catch (SQLException e) {
            System.out.println("Error creating tables: " + e.getMessage());
        }
    }
}

package moviebooking;

import java.sql.*;
import java.util.Scanner;

public class Booking {
    Config config = new Config();
    Scanner sc = new Scanner(System.in);

    public void addBooking() {
        System.out.print("Enter User ID: ");
        int userId = sc.nextInt();
        System.out.print("Enter Movie ID: ");
        int movieId = sc.nextInt();
        System.out.print("Enter Number of Seats: ");
        int seats = sc.nextInt();

        String query = "INSERT INTO tbl_bookings (user_id, movie_id, seats, status) VALUES (?, ?, ?, ?)";
        try (Connection con = config.connectDB(); PreparedStatement pstmt = con.prepareStatement(query)) {
            pstmt.setInt(1, userId);
            pstmt.setInt(2, movieId);
            pstmt.setInt(3, seats);
            pstmt.setString(4, "Booked");
            pstmt.executeUpdate();
            System.out.println("Booking added successfully.");
        } catch (SQLException e) {
            System.out.println("Error adding booking: " + e.getMessage());
        }
    }

    public void viewBookings() {
        String query = "SELECT b.booking_id, u.Name, m.title, b.seats, b.status FROM tbl_bookings b " +
                       "JOIN tbl_user u ON b.user_id = u.ID " +
                       "JOIN tbl_movies m ON b.movie_id = m.movie_id";
        try (Connection con = config.connectDB(); Statement stmt = con.createStatement(); ResultSet rs = stmt.executeQuery(query)) {
            System.out.printf("%-5s %-15s %-20s %-10s %-10s%n", "ID", "User", "Movie", "Seats", "Status");
            while (rs.next()) {
                System.out.printf("%-5d %-15s %-20s %-10d %-10s%n",
                        rs.getInt("booking_id"),
                        rs.getString("Name"),
                        rs.getString("title"),
                        rs.getInt("seats"),
                        rs.getString("status"));
            }
        } catch (SQLException e) {
            System.out.println("Error viewing bookings: " + e.getMessage());
        }
    }
}

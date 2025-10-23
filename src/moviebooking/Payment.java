package moviebooking;

import java.sql.*;
import java.util.Scanner;

public class Payment {
    Config config = new Config();
    Scanner sc = new Scanner(System.in);

    public void addPayment() {
        System.out.print("Enter Booking ID: ");
        int bookingId = sc.nextInt();
        System.out.print("Enter User ID: ");
        int userId = sc.nextInt();
        System.out.print("Enter Total Amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();
        System.out.print("Enter Payment Method: ");
        String method = sc.nextLine();

        String query = "INSERT INTO tbl_payments (booking_id, user_id, total_amount, method, payment_status, payment_date) " +
                       "VALUES (?, ?, ?, ?, ?, datetime('now'))";
        try (Connection con = config.connectDB(); PreparedStatement pstmt = con.prepareStatement(query)) {
            pstmt.setInt(1, bookingId);
            pstmt.setInt(2, userId);
            pstmt.setDouble(3, amount);
            pstmt.setString(4, method);
            pstmt.setString(5, "Paid");
            pstmt.executeUpdate();
            System.out.println("Payment recorded successfully.");
        } catch (SQLException e) {
            System.out.println("Error recording payment: " + e.getMessage());
        }
    }

    public void viewPayments() {
        String query = "SELECT * FROM tbl_payments";
        try (Connection con = config.connectDB(); Statement stmt = con.createStatement(); ResultSet rs = stmt.executeQuery(query)) {
            System.out.printf("%-5s %-10s %-10s %-10s %-10s %-15s %-20s%n",
                    "ID", "BookID", "UserID", "Amount", "Method", "Status", "Date");
            while (rs.next()) {
                System.out.printf("%-5d %-10d %-10d %-10.2f %-10s %-15s %-20s%n",
                        rs.getInt("payment_id"),
                        rs.getInt("booking_id"),
                        rs.getInt("user_id"),
                        rs.getDouble("total_amount"),
                        rs.getString("method"),
                        rs.getString("payment_status"),
                        rs.getString("payment_date"));
            }
        } catch (SQLException e) {
            System.out.println("Error viewing payments: " + e.getMessage());
        }
    }
}

package moviebooking;

import java.sql.*;
import java.util.Scanner;

public class User {
    Config config = new Config();
    Scanner sc = new Scanner(System.in);

    public String login() {
        System.out.print("Enter Email: ");
        String email = sc.nextLine();
        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        String query = "SELECT * FROM tbl_user WHERE Email = ? AND Password = ?";
        try (Connection con = config.connectDB(); PreparedStatement pstmt = con.prepareStatement(query)) {
            pstmt.setString(1, email);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                String name = rs.getString("Name");
                String role = rs.getString("Role");
                System.out.println("Welcome, " + name + " (" + role + ")");
                return role;
            } else {
                System.out.println("Invalid email or password.");
                return null;
            }
        } catch (SQLException e) {
            System.out.println("Login error: " + e.getMessage());
            return null;
        }
    }

    public void addUser() {
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Email: ");
        String email = sc.nextLine();
        System.out.print("Enter Contact Number: ");
        String cnum = sc.nextLine();
        System.out.print("Enter Role (Admin/Staff): ");
        String role = sc.nextLine();
        System.out.print("Enter Password: ");
        String pass = sc.nextLine();

        String query = "INSERT INTO tbl_user (Name, Email, Cnumber, Role, Status, Password) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = config.connectDB(); PreparedStatement pstmt = con.prepareStatement(query)) {
            pstmt.setString(1, name);
            pstmt.setString(2, email);
            pstmt.setString(3, cnum);
            pstmt.setString(4, role);
            pstmt.setString(5, "Active");
            pstmt.setString(6, pass);
            pstmt.executeUpdate();
            System.out.println("User added successfully.");
        } catch (SQLException e) {
            System.out.println("Error adding user: " + e.getMessage());
        }
    }

    public void viewUsers() {
        String query = "SELECT * FROM tbl_user";
        try (Connection con = config.connectDB(); Statement stmt = con.createStatement(); ResultSet rs = stmt.executeQuery(query)) {
            System.out.printf("%-5s %-15s %-20s %-15s %-10s %-10s%n", "ID", "Name", "Email", "Contact", "Role", "Status");
            while (rs.next()) {
                System.out.printf("%-5d %-15s %-20s %-15s %-10s %-10s%n",
                        rs.getInt("ID"),
                        rs.getString("Name"),
                        rs.getString("Email"),
                        rs.getString("Cnumber"),
                        rs.getString("Role"),
                        rs.getString("Status"));
            }
        } catch (SQLException e) {
            System.out.println("Error viewing users: " + e.getMessage());
        }
    }

    public void deleteUser() {
        System.out.print("Enter User ID to delete: ");
        int id = sc.nextInt();

        String query = "DELETE FROM tbl_user WHERE ID = ?";
        try (Connection con = config.connectDB(); PreparedStatement pstmt = con.prepareStatement(query)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            System.out.println("User deleted successfully.");
        } catch (SQLException e) {
            System.out.println("Error deleting user: " + e.getMessage());
        }
    }
}

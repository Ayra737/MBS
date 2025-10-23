package moviebooking;

import java.sql.*;
import java.util.Scanner;

public class Movie {
    Config config = new Config();
    Scanner sc = new Scanner(System.in);

    public void addMovie() {
        System.out.print("Enter Movie Title: ");
        String title = sc.nextLine();
        System.out.print("Enter Genre: ");
        String genre = sc.nextLine();
        System.out.print("Enter Duration: ");
        String duration = sc.nextLine();
        System.out.print("Enter Show Time: ");
        String showTime = sc.nextLine();
        System.out.print("Enter Theater: ");
        String theater = sc.nextLine();

        String query = "INSERT INTO tbl_movies (title, genre, duration, show_time, theater, status) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = config.connectDB(); PreparedStatement pstmt = con.prepareStatement(query)) {
            pstmt.setString(1, title);
            pstmt.setString(2, genre);
            pstmt.setString(3, duration);
            pstmt.setString(4, showTime);
            pstmt.setString(5, theater);
            pstmt.setString(6, "Available");
            pstmt.executeUpdate();
            System.out.println("Movie added successfully.");
        } catch (SQLException e) {
            System.out.println("Error adding movie: " + e.getMessage());
        }
    }

    public void viewMovies() {
        String query = "SELECT * FROM tbl_movies";
        try (Connection con = config.connectDB(); Statement stmt = con.createStatement(); ResultSet rs = stmt.executeQuery(query)) {
            System.out.printf("%-5s %-20s %-15s %-10s %-15s %-15s %-10s%n",
                    "ID", "Title", "Genre", "Duration", "Show Time", "Theater", "Status");
            while (rs.next()) {
                System.out.printf("%-5d %-20s %-15s %-10s %-15s %-15s %-10s%n",
                        rs.getInt("movie_id"),
                        rs.getString("title"),
                        rs.getString("genre"),
                        rs.getString("duration"),
                        rs.getString("show_time"),
                        rs.getString("theater"),
                        rs.getString("status"));
            }
        } catch (SQLException e) {
            System.out.println("Error viewing movies: " + e.getMessage());
        }
    }
}

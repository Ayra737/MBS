package moviebooking;

import java.util.Scanner;

public class MovieBookingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Config config = new Config();
        config.createTables();

        User user = new User();
        Movie movie = new Movie();
        Booking booking = new Booking();
        Payment payment = new Payment();

        while (true) {
            System.out.println("\n=== MOVIE BOOKING SYSTEM ===");
            System.out.println("[1] Login");
            System.out.println("[2] Register (Admin/Staff)");
            System.out.println("[0] Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 : {
                    String role = user.login();
                    if (role != null) {
                        if (role.equalsIgnoreCase("Admin")) {
                            adminMenu(user, movie, booking, payment, sc);
                        } else if (role.equalsIgnoreCase("Staff")) {
                            staffMenu(movie, booking, payment, sc);
                        }
                    }
                }
                case 2 : user.addUser();
                case 0 : {
                    System.out.println("Exiting system...");
                    System.exit(0);
                }
                default : System.out.println("Invalid choice.");
            }
        }
    }

    public static void adminMenu(User user, Movie movie, Booking booking, Payment payment, Scanner sc) {
        int choice;
        do {
            System.out.println("\n=== ADMIN MENU ===");
            System.out.println("[1] Manage Users");
            System.out.println("[2] Manage Movies");
            System.out.println("[3] Manage Bookings");
            System.out.println("[4] Manage Payments");
            System.out.println("[0] Logout");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 : {
                    int sub;
                    do {
                        System.out.println("\n-- User Management --");
                        System.out.println("[1] Add User");
                        System.out.println("[2] View Users");
                        System.out.println("[3] Delete User");
                        System.out.println("[0] Back");
                        System.out.print("Enter choice: ");
                        sub = sc.nextInt();
                        sc.nextLine();

                        switch (sub) {
                            case 1 : user.addUser();
                            case 2 : user.viewUsers();
                            case 3 : user.deleteUser();
                            case 0 : System.out.println("Returning to Admin Menu...");
                            default : System.out.println("Invalid choice.");
                        }
                    } while (sub != 0);
                }
                case 2 : {
                    int sub;
                    do {
                        System.out.println("\n-- Movie Management --");
                        System.out.println("[1] Add Movie");
                        System.out.println("[2] View Movies");
                        System.out.println("[0] Back");
                        System.out.print("Enter choice: ");
                        sub = sc.nextInt();
                        sc.nextLine();

                        switch (sub) {
                            case 1 : movie.addMovie();
                            case 2 : movie.viewMovies();
                            case 0 : System.out.println("Returning to Admin Menu...");
                            default : System.out.println("Invalid choice.");
                        }
                    } while (sub != 0);
                }
                case 3 : {
                    int sub;
                    do {
                        System.out.println("\n-- Booking Management --");
                        System.out.println("[1] View Bookings");
                        System.out.println("[0] Back");
                        System.out.print("Enter choice: ");
                        sub = sc.nextInt();
                        sc.nextLine();

                        switch (sub) {
                            case 1 : booking.viewBookings();
                            case 0 : System.out.println("Returning to Admin Menu...");
                            default : System.out.println("Invalid choice.");
                        }
                    } while (sub != 0);
                }
                case 4 : {
                    int sub;
                    do {
                        System.out.println("\n-- Payment Management --");
                        System.out.println("[1] View Payments");
                        System.out.println("[0] Back");
                        System.out.print("Enter choice: ");
                        sub = sc.nextInt();
                        sc.nextLine();

                        switch (sub) {
                            case 1 : payment.viewPayments();
                            case 0 : System.out.println("Returning to Admin Menu...");
                            default : System.out.println("Invalid choice.");
                        }
                    } while (sub != 0);
                }
                case 0 : System.out.println("Logging out...");
                default : System.out.println("Invalid choice.");
            }
        } while (choice != 0);
    }

    public static void staffMenu(Movie movie, Booking booking, Payment payment, Scanner sc) {
        int choice;
        do {
            System.out.println("\n=== STAFF MENU ===");
            System.out.println("[1] View Movies");
            System.out.println("[2] Book Movie");
            System.out.println("[3] View Bookings");
            System.out.println("[4] Add Payment");
            System.out.println("[5] View Payments");
            System.out.println("[0] Logout");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: movie.viewMovies();
                case 2 : booking.addBooking();
                case 3 : booking.viewBookings();
                case 4 : payment.addPayment();
                case 5 : payment.viewPayments();
                case 0 : System.out.println("Logging out...");
                default : System.out.println("Invalid choice.");
            }
        } while (choice != 0);
    }
}

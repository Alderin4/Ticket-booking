package com.kce.cinema.main;

import com.kce.cinema.model.*;
import com.kce.cinema.service.*;
import com.kce.cinema.exception.BookingException;

import java.util.*;

public class CinemaApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ShowService showService = new ShowService();
        BookingService bookingService = new BookingService();
        ConcessionService concessionService = new ConcessionService();

        Map<Integer, Customer> customers = new HashMap<>();
        int customerCounter = 100;

        boolean running = true;

        while (running) {
            System.out.println("\n--- Cinema Ticketing System ---");
            System.out.println("1. Add Movie");
            System.out.println("2. Schedule Show");
            System.out.println("3. Add Customer");
            System.out.println("4. Book Seats");
            System.out.println("5. Cancel Booking");
            System.out.println("6. Order Concessions");
            System.out.println("7. Display Shows & Availability");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    sc.nextLine();
                    System.out.print("Enter movie title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter genre: ");
                    String genre = sc.nextLine();
                    System.out.print("Enter duration (in minutes): ");
                    int duration = sc.nextInt();
                    Movie movie = new Movie(title, genre, duration);
                    System.out.println("Movie added: " + movie.getTitle());
                    break;

                case 2:
                    sc.nextLine();
                    System.out.print("Enter movie title: ");
                    String mTitle = sc.nextLine();
                    System.out.print("Enter genre: ");
                    String mGenre = sc.nextLine();
                    System.out.print("Enter duration (in minutes): ");
                    int mDuration = sc.nextInt();
                    Movie newMovie = new Movie(mTitle, mGenre, mDuration);

                    System.out.print("Enter screen ID: ");
                    int screenId = sc.nextInt();
                    System.out.print("Enter screen capacity: ");
                    int capacity = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter show time (e.g., 6:00 PM): ");
                    String time = sc.nextLine();

                    Screen screen = new Screen(screenId, capacity);
                    Show show = showService.scheduleShow(newMovie, screen, time);
                    System.out.println("Show scheduled successfully! Show ID: " + show.getShowId());
                    break;

                case 3:
                    sc.nextLine();
                    System.out.print("Enter customer name: ");
                    String name = sc.nextLine();
                    Customer customer = new Customer(++customerCounter, name);
                    customers.put(customer.getCustomerId(), customer);
                    System.out.println("Customer added! ID: " + customer.getCustomerId());
                    break;

                case 4:
                    System.out.print("Enter customer ID: ");
                    int custId = sc.nextInt();
                    Customer bookingCustomer = customers.get(custId);
                    if (bookingCustomer == null) {
                        System.out.println("Customer not found.");
                        break;
                    }

                    System.out.print("Enter show ID: ");
                    int showId = sc.nextInt();
                    Show selectedShow = showService.getShowById(showId);
                    if (selectedShow == null) {
                        System.out.println("Show not found.");
                        break;
                    }

                    sc.nextLine();
                    System.out.print("Enter seat numbers to book (comma-separated): ");
                    String seatInput = sc.nextLine();
                    String[] seatTokens = seatInput.split(",");
                    List<Integer> seatNumbers = new ArrayList<>();
                    for (String token : seatTokens) {
                        seatNumbers.add(Integer.parseInt(token.trim()));
                    }

                    try {
                        Booking booking = bookingService.createBooking(bookingCustomer, selectedShow, seatNumbers);
                        System.out.println("Booking successful! Booking ID: " + booking.getBookingId());

                        System.out.print("Confirm payment now? (yes/no): ");
                        String confirm = sc.nextLine();
                        if (confirm.equalsIgnoreCase("yes")) {
                            bookingService.confirmPayment(booking);
                            System.out.println("Payment confirmed.");
                        }
                    } catch (BookingException e) {
                        System.out.println("Booking failed: " + e.getMessage());
                    }
                    break;

                case 5:
                    System.out.print("Enter booking ID to cancel: ");
                    int cancelId = sc.nextInt();
                    Booking toCancel = null;
                    for (Booking b : bookingService.getAllBookings()) {
                        if (b.getBookingId() == cancelId) {
                            toCancel = b;
                            break;
                        }
                    }
                    if (toCancel != null) {
                        bookingService.cancelBooking(toCancel);
                        System.out.println("Booking cancelled.");
                    } else {
                        System.out.println("Booking not found.");
                    }
                    break;

                case 6:
                    sc.nextLine();
                    System.out.print("Link order to booking? (yes/no): ");
                    String link = sc.nextLine();
                    Booking linkedBooking = null;
                    if (link.equalsIgnoreCase("yes")) {
                        System.out.print("Enter booking ID: ");
                        int bId = sc.nextInt();
                        sc.nextLine();
                        for (Booking b : bookingService.getAllBookings()) {
                            if (b.getBookingId() == bId) {
                                linkedBooking = b;
                                break;
                            }
                        }
                        if (linkedBooking == null) {
                            System.out.println("Booking not found.");
                            break;
                        }
                    }

                    System.out.print("Enter items (e.g., Popcorn=2,Soda=1): ");
                    String itemInput = sc.nextLine();
                    String[] itemPairs = itemInput.split(",");
                    Map<String, Integer> items = new HashMap<>();
                    for (String pair : itemPairs) {
                        String[] parts = pair.split("=");
                        items.put(parts[0].trim(), Integer.parseInt(parts[1].trim()));
                    }

                    ConcessionOrder order = concessionService.placeOrder(items, linkedBooking);
                    double total = concessionService.calculateTotal(items);

                    System.out.println("\n--- Concession Receipt ---");
                    if (linkedBooking != null) {
                        System.out.println("Linked Booking ID: " + linkedBooking.getBookingId());
                    }
                    System.out.println("Items Ordered:");
                    for (Map.Entry<String, Integer> entry : items.entrySet()) {
                        System.out.println("- " + entry.getKey() + " x" + entry.getValue());
                    }
                    System.out.println("Total Amount: ₹" + total);
                    break;

                case 7:
                    showService.displayAvailability();
                    break;

                case 8:
                    running = false;
                    System.out.println("Exiting... Thank you for using Cinema Ticketing System!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }

        sc.close();
    }
}

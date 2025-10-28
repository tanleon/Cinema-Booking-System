package CineplexABC;

import java.io.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class UI {

    private static List<Movie> movies = new ArrayList<>();
    private static List<Showtime> showtimes = new ArrayList<>();
    private static List<Member> members = new ArrayList<>();

    public static void main(String[] args) {
        loadMovies("movies.txt");
        loadShowtimes("showtimes.txt");
        loadMembers("members.txt");

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Cineplex ABC: Movie ticket booking system");
            System.out.print("Enter your email to login: ");
            String email = scanner.nextLine().trim().toLowerCase();

            Member member = findMemberByEmail(email);
            if (member == null) {
                System.out.println("Member not found. Please register first.");
                continue; // Restart the process if member not found
            }

            System.out.print("Enter movie name to search: ");
            String movieName = scanner.nextLine().trim();

            Movie movie = findMovieByName(movieName);
            if (movie == null) {
                System.out.println("Movie not found.");
                continue; // Restart the process if movie not found
            }

            System.out.println("Available showtimes for " + movieName + " (" + movie.getCategory() + "):");
            List<Showtime> availableShowtimes = findShowtimesByMovie(movie);
            for (int i = 0; i < availableShowtimes.size(); i++) {
                Showtime showtime = availableShowtimes.get(i);
                System.out.println(i + 1 + ". " + showtime.getDate() + " " + showtime.getTime() + " Hall: " + showtime.getHall().getHallNumber() + " Available Seats: " + showtime.getHall().getAvailableSeats());
            }

            System.out.print("Select a showtime (1-" + availableShowtimes.size() + "): ");
            int showtimeIndex = scanner.nextInt() - 1;
            Showtime selectedShowtime = availableShowtimes.get(showtimeIndex);
            scanner.nextLine(); // Consume the newline left-over

            int adultTickets = 0;
            int childrenTickets = 0;
            int okuTickets = 0;
            int seniorTickets = 0;
            int studentTickets = 0;
            int totalTickets = 0;

            while (totalTickets < 1) {
                boolean validInput = false;

                while (!validInput) {
                    try {
                        System.out.print("Enter number of Adult tickets: ");
                        adultTickets = scanner.nextInt();

                        System.out.print("Enter number of Children tickets: ");
                        childrenTickets = scanner.nextInt();

                        System.out.print("Enter number of OKU tickets: ");
                        okuTickets = scanner.nextInt();

                        System.out.print("Enter number of Senior tickets: ");
                        seniorTickets = scanner.nextInt();

                        System.out.print("Enter number of Student tickets: ");
                        studentTickets = scanner.nextInt();
                        scanner.nextLine(); // Consume the newline left-over

                        totalTickets = adultTickets + childrenTickets + okuTickets + seniorTickets + studentTickets;

                        if (totalTickets < 1) {
                            System.out.println("Total tickets must be at least 1\n");
                        } else if (totalTickets > 50){
                        	System.out.println("Cannot book more than 50 Tickets at a time\n");
                        } else {
                            validInput = true; // Exit loop if valid input
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("Please enter valid integers only.\n");
                        scanner.nextLine(); // Clear the invalid input
                    }
                }
            }
            
            Booking booking = new Booking(generateBookingId(), member, movie, selectedShowtime, 0, totalTickets);

            double totalPrice = booking.calculateTotalPrice(adultTickets, childrenTickets, okuTickets, seniorTickets, studentTickets,  selectedShowtime.getShowtimeCategory(), selectedShowtime.getTime(), movie.getCategory());
            
            String formattedPrice = String.format("%.2f", totalPrice);

            System.out.println("Total tickets: " + totalTickets);
            System.out.println("Total price: RM" + formattedPrice);

            // Ask user whether to proceed with payment or cancel
            System.out.print("Do you want to proceed with payment (yes/no)? ");
            String response = scanner.nextLine().trim().toLowerCase();

            if (response.equals("yes")) {
                if (selectedShowtime.getHall().bookSeats(totalTickets)) {

                    System.out.print("Enter your preferred payment method (1. Credit Card, 2. Online Banking): ");

                    String paymentMethod = "";
                    boolean validInput = false;

                    while (!validInput) {
                        String option = scanner.nextLine().trim().toLowerCase();

                        switch (option) {
                            case "1":
                                paymentMethod = "Credit Card";
                                validInput = true;
                                break;
                            case "2":
                                paymentMethod = "Online Banking";
                                validInput = true;
                                break;
                            default:
                                System.out.println("Invalid option. Please enter 1 for Credit Card or 2 for Online Banking:");
                                break;
                        }
                    }

                 // Correct instantiation of paymentProcessor using either a real or stub implementation
                    PaymentProcessor paymentProcessor = new Payment(totalPrice, paymentMethod); // or PaymentStub()

                    // Assuming 'booking' is an instance of Booking
                    booking.processPayment(paymentProcessor);

                    if (booking.getStatus().equals("Successful")) {
                        System.out.println("Booking successful! Tickets have been emailed to you.");
                    } else {
                        booking.cancelBooking();
                        System.out.println("Payment unsuccessful. Booking cancelled.");
                    }
                } else {
                    System.out.println("Not enough available seats." + " Only " + selectedShowtime.getHall().getAvailableSeats() + " seats available.");
                }
            } else {
                System.out.println("Booking cancelled. Please start again.");
            }
        }
    }

    private static void loadMovies(String filename) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] details = line.split(",");
                movies.add(new Movie(details[0].trim(), details[1].trim()));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void loadShowtimes(String filename) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] details = line.split(",");
                Movie movie = findMovieByName(details[0].trim());
                CinemaHall hall = new CinemaHall(Integer.parseInt(details[3].trim()), Integer.parseInt(details[4].trim()));
                showtimes.add(new Showtime(movie, details[1].trim(), details[2].trim(), hall));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void loadMembers(String filename) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] details = line.split(",");
                String email = details[0].trim().toLowerCase();
                Date birthdate = dateFormat.parse(details[1].trim());
                String category = details[2].trim();
                members.add(new Member(email, birthdate, category));
            }
        } catch (IOException e) {
            System.err.println("IOException while loading members: " + e.getMessage());
        } catch (ParseException e) {
            System.err.println("ParseException while parsing date: " + e.getMessage());
        }
    }

    private static Movie findMovieByName(String name) {
        for (Movie movie : movies) {
            if (movie.getName().equalsIgnoreCase(name.trim())) {
                return movie;
            }
        }
        return null;
    }

    private static List<Showtime> findShowtimesByMovie(Movie movie) {
        List<Showtime> movieShowtimes = new ArrayList<>();
        for (Showtime showtime : showtimes) {
            if (showtime.getMovie().equals(movie)) {
                movieShowtimes.add(showtime);
            }
        }
        return movieShowtimes;
    }

    private static Member findMemberByEmail(String email) {
        for (Member member : members) {
            if (member.getEmail().equalsIgnoreCase(email.trim())) {
                return member;
            }
        }
        return null;
    }

    private static int generateBookingId() {
        return (int) (Math.random() * 100000);
    }
    
}

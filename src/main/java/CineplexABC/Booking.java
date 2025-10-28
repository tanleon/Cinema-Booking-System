package CineplexABC;

import java.util.*;

public class Booking {
    private int bookingId;
    private Member member;
    private Movie movie;
    private Showtime showtime;
    private int seatsBooked;
    private double totalPrice;
    private String status; // "Booked", "Payment Successful", "Payment Unsuccessful", "Cancelled"

    public Booking(int bookingId, Member member, Movie movie, Showtime showtime, int totalTickets, double totalPrice) {
        this.bookingId = bookingId;
        this.member = member;
        this.movie = movie;
        this.showtime = showtime;
        this.seatsBooked = totalTickets;
        this.totalPrice = totalPrice;
        this.status = "Booked";
    }

    // Method to calculate the price based on user category, showtime category, and time
    public double calculatePrice(String userCategory, String showtimeCategory, String time, String category) {
        // Predefined categories
        String[] validShowtimeCategories = {
            "Weekday (excluding Wednesday)", "Wednesday", "Weekend",
            "Public Holiday", "Public Holiday & Weekend", "Public Holiday & Wednesday"
        };
        String[] validCategories = { "Normal", "3D", "IMAX" };
        
        // Validate showtimeCategory
        boolean validShowtimeCategory = false;
        for (String validCategory : validShowtimeCategories) {
            if (validCategory.equals(showtimeCategory)) {
                validShowtimeCategory = true;
                break;
            }
        }
        if (!validShowtimeCategory) {
            throw new IllegalArgumentException("Invalid showtime category");
        }

        // Validate time format (HH:mm)
        try {
            String[] timeParts = time.split(":");
            if (timeParts.length != 2) {
                throw new IllegalArgumentException("Invalid time format");
            }
            int hour = Integer.parseInt(timeParts[0]);
            int minute = Integer.parseInt(timeParts[1]);
            if (hour < 0 || hour >= 24 || minute < 0 || minute >= 60) {
                throw new IllegalArgumentException("Invalid time value");
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid time format");
        }

        double normalPrice = 10.0;
        double price = normalPrice;

        // Apply the weekday rule for all people
        String[] timeParts = time.split(":");
        int hour = Integer.parseInt(timeParts[0]);

        if (showtimeCategory.equals("Weekday (excluding Wednesday)")) {
            if (hour < 13) {  // Before 1pm
                price = 9.0;
            } else {  // After 1pm
                price = 10.0;
            }
        }

        switch (userCategory) {
            case "OKU":
                if (showtimeCategory.equals("Wednesday") || showtimeCategory.equals("Public Holiday & Wednesday")) {
                    price = 8.0;
                }
                price *= 0.95;
                break;
            case "Senior":
                price = 9.0;
                if (showtimeCategory.equals("Wednesday") || showtimeCategory.equals("Public Holiday & Wednesday")) {
                    price = 8.0;
                }
                break;
            case "Children":
                price = 9.0;
                if (showtimeCategory.equals("Wednesday") || showtimeCategory.equals("Public Holiday & Wednesday")) {
                    price = 8.0;
                }
                break;
            case "Student":
                if (showtimeCategory.equals("Wednesday") || showtimeCategory.equals("Public Holiday & Wednesday")) {
                    price = 8.0;
                } else if (hour < 18) {  // Before 6pm
                    price = 9.0;
                } else {  // After 6pm
                    price = 10.0;
                }
                break;
            case "Adult":
                if (showtimeCategory.equals("Wednesday") || showtimeCategory.equals("Public Holiday & Wednesday")) {
                    price = 8.0;
                }
                break;
            default:
                throw new IllegalArgumentException("Invalid user category");
        }

        // Additional pricing rules for weekends, public holidays, and special categories
        if (showtimeCategory.equals("Weekend") || showtimeCategory.equals("Public Holiday") ||
            showtimeCategory.equals("Public Holiday & Weekend") || showtimeCategory.equals("Public Holiday & Wednesday")) {
            price += 2.0;
        }

        // Validate category
        boolean validCategory = false;
        for (String validCat : validCategories) {
            if (validCat.equals(category)) {
                validCategory = true;
                break;
            }
        }
        if (!validCategory) {
            throw new IllegalArgumentException("Invalid category");
        }

        if (category.equals("3D") || category.equals("IMAX")) {
            price += 4.0;
        }

        return price;
    }


    // New method to calculate total price based on the number of tickets and categories
    public double calculateTotalPrice(int adultTickets, int childrenTickets, int okuTickets, int seniorTickets, int studentTickets,
    	    String showtimeCategory, String time, String category) {
    	    // Validate that ticket counts are non-negative
    	    if (adultTickets < 0 || childrenTickets < 0 || okuTickets < 0 || seniorTickets < 0 || studentTickets < 0) {
    	        throw new IllegalArgumentException("Ticket counts cannot be negative");
    	    }

    	    // Calculate total number of tickets
    	    int totalTickets = adultTickets + childrenTickets + okuTickets + seniorTickets + studentTickets;

    	    // Calculate total price by summing up the prices for each category
    	    double totalPrice = (calculatePrice("Adult", showtimeCategory, time, category) * adultTickets) +
    	        (calculatePrice("Children", showtimeCategory, time, category) * childrenTickets) +
    	        (calculatePrice("OKU", showtimeCategory, time, category) * okuTickets) +
    	        (calculatePrice("Senior", showtimeCategory, time, category) * seniorTickets) +
    	        (calculatePrice("Student", showtimeCategory, time, category) * studentTickets);

    	    // Update the instance variables
    	    this.seatsBooked = totalTickets;
    	    this.totalPrice = totalPrice;

    	    return totalPrice;
    	}


    public void cancelBooking() {
        showtime.getHall().releaseSeats(seatsBooked);
        status = "Cancelled";
        showtime.getHall().updateStatus(); // Update showtime status after cancellation
    }
    
    public void processPayment(PaymentProcessor paymentProcessor) {
        String paymentStatus = paymentProcessor.makePayment(bookingId, totalPrice, member.getEmail());
        this.status = paymentProcessor.updatePaymentStatus(bookingId, paymentStatus);
        if ("Payment Successful".equals(paymentStatus)) {
            paymentProcessor.sendEmail(bookingId, paymentStatus, member.getEmail());
        }
    }
    
    // Getters and Setters
    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public Member getMember() {
        return member;
    }

    public void setMember(Member member) {
        this.member = member;
    }

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    public Showtime getShowtime() {
        return showtime;
    }

    public void setShowtime(Showtime showtime) {
        this.showtime = showtime;
    }

    public int getSeatsBooked() {
        return seatsBooked;
    }

    public void setSeatsBooked(int seatsBooked) {
        this.seatsBooked = seatsBooked;
    }

    public double getTotalPrice() {
        return totalPrice;
    }
    
    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }


    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

package CineplexABC;

public class CinemaHall {
    private int hallNumber;
    private int totalSeats;
    private int availableSeats;
    private int bookedSeats;
    private String status; // "Available", "Fully Booked", "Not Available", "Repair"

    public CinemaHall(int hallNumber, int totalSeats) {
        if (hallNumber <= 0) {
            throw new IllegalArgumentException("Hall number must be positive.");
        }
        if (totalSeats <= 0) {
            throw new IllegalArgumentException("Total seats must be positive.");
        }
        this.hallNumber = hallNumber;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats;
        this.bookedSeats = 0;
        this.status = "Available";
    }

    public void updateStatus() {
        if (bookedSeats >= totalSeats || availableSeats == 0) {
            status = "Fully Booked";
        } else {
            status = "Available";
        }
    }

    public boolean bookSeats(int numberOfSeats) {
        if (numberOfSeats <= 0) {
            throw new IllegalArgumentException("Number of seats must be positive.");
        }
        if (numberOfSeats > availableSeats) {
            throw new IllegalArgumentException("Cannot book more seats than available.");
        }
        bookedSeats += numberOfSeats;
        availableSeats -= numberOfSeats;
        updateStatus();
        return true;
    }

    public void releaseSeats(int numberOfSeats) {
        if (numberOfSeats <= 0) {
            throw new IllegalArgumentException("Number of seats must be positive.");
        }
        if (numberOfSeats > bookedSeats) {
            throw new IllegalArgumentException("Cannot release more seats than are booked.");
        }
        bookedSeats -= numberOfSeats;
        availableSeats += numberOfSeats;
        updateStatus();
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        if (availableSeats < 0 || availableSeats > totalSeats) {
            throw new IllegalArgumentException("Available seats must be between 0 and total seats.");
        }
        this.availableSeats = availableSeats;
        updateStatus();
    }

    public int getBookedSeats() {
        return bookedSeats;
    }

    public void setBookedSeats(int bookedSeats) {
        if (bookedSeats < 0 || bookedSeats > totalSeats) {
            throw new IllegalArgumentException("Booked seats must be between 0 and total seats.");
        }
        this.bookedSeats = bookedSeats;
        updateStatus();
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public void setTotalSeats(int totalSeats) {
        if (totalSeats <= 0) {
            throw new IllegalArgumentException("Total seats must be positive.");
        }
        this.totalSeats = totalSeats;
        updateStatus();
    }

    public int getHallNumber() {
        return hallNumber;
    }

    public void setHallNumber(int hallNumber) {
        if (hallNumber <= 0) {
            throw new IllegalArgumentException("Hall number must be positive.");
        }
        this.hallNumber = hallNumber;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        if (!status.equals("Available") && !status.equals("Fully Booked") && !status.equals("Not Available") && !status.equals("Repair")) {
            throw new IllegalArgumentException("Invalid status.");
        }
        this.status = status;
    }
}

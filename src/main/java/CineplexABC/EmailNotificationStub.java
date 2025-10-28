package CineplexABC;

public class EmailNotificationStub {
    public void sendEmail(int bookingID, String paymentStatus, String userEmail) {
        // Simulated behavior for sending email
        System.out.println("Stub: Email sent to " + userEmail + " with status: " + paymentStatus);
    }
}


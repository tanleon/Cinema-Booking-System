package CineplexABC;

public class PaymentStub implements PaymentProcessor {

    @Override
    public String makePayment(int bookingId, double totalTicketPrice, String userEmail) {
        // Simulate a successful payment for testing
        return "Payment Successful";
    }

    @Override
    public void sendEmail(int bookingId, String paymentStatus, String userEmail) {
        // Simulate sending an email
        System.out.println("Email sent to: " + userEmail);
    }

    @Override
    public String updatePaymentStatus(int bookingId, String paymentStatus) {
        // Return the same status for testing
        return paymentStatus;
    }
}

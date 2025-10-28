package CineplexABC;

public interface PaymentProcessor {
    String makePayment(int bookingID, double totalTicketPrice, String userEmail);
    void sendEmail(int bookingID, String paymentStatus, String userEmail);
    String updatePaymentStatus(int bookingID, String paymentStatus);
}

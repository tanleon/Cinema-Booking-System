package CineplexABC;

public class Payment implements PaymentProcessor {
    private double totalPrice;
    private String paymentMethod;

    public Payment(double totalPrice, String paymentMethod) {
        this.totalPrice = totalPrice;
        this.paymentMethod = paymentMethod;
    }

    @Override
    public String makePayment(int bookingID, double totalTicketPrice, String userEmail) {
        // Implement the payment logic here
        // For example, return "Payment Successful" or "Payment Failed"
        return "Payment Successful";
    }

    @Override
    public void sendEmail(int bookingID, String paymentStatus, String userEmail) {
        // Implement the email-sending logic here
        System.out.println("Email sent to " + userEmail + " with status: " + paymentStatus);
    }

    @Override
    public String updatePaymentStatus(int bookingID, String paymentStatus) {
        // Update the payment status and return the new status
        return paymentStatus.equals("Payment Successful") ? "Successful" : "Failed";
    }
}

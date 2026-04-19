public class Payment {
    private int paymentId;
    private int ticketId;
    private double amount;
    private String method;
    private String status;

    public Payment(int paymentId, int ticketId, double amount, String method) {
        this.paymentId = paymentId;
        this.ticketId = ticketId;
        this.amount = amount;
        this.method = method;
        this.status = "Pending";
    }

    public boolean pay() {
        System.out.println("Processing payment for Ticket ID: " + ticketId);
        System.out.println("Paying RM" + amount + " using " + method + "...");
        if (amount > 0) {
            status = "Success";
            System.out.println("Payment successful!");
            return true;
        } else {
            status = "Failed";
            System.out.println("Payment failed!");
            return false;
        }
    }

    public void displayPayment() {
        System.out.println("Payment ID: " + paymentId);
        System.out.println("Ticket ID: " + ticketId);
        System.out.println("Amount: RM" + amount);
        System.out.println("Method: " + method);
        System.out.println("Status: " + status);
    }

    public int getTicketId() {
        return ticketId;
    }
}

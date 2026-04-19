public class Ticket {
    private int ticketId;
    private String type;
    private double price;
    private int eventId;
    private int userId;
    private String bookingId;

    public Ticket(int ticketId, String type, double price, int eventId, int userId) {
        this.ticketId = ticketId;
        this.type = type;
        this.price = price;
        this.eventId = eventId;
        this.userId = userId;
        this.bookingId = "BK" + System.currentTimeMillis();
    }

    public void displayTicket() {
        System.out.println("Ticket ID: " + ticketId);
        System.out.println("Type: " + type);
        System.out.println("Price: RM" + price);
        System.out.println("Booking ID: " + bookingId);
    }

    public int getTicketId() { return ticketId; }
    public String getType() { return type; }
    public double getPrice() { return price; }
    public int getEventId() { return eventId; }
    public int getUserId() { return userId; }
    public String getBookingId() { return bookingId; }
}

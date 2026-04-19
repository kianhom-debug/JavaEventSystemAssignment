public class Notification {
    private int notificationId;
    private String message;
    private String date;

    public Notification(int notificationId, String message, String date) {
        this.notificationId = notificationId;
        this.message = message;
        this.date = date;
    }

    public void sendNotification() {
        System.out.println("Notification sent: " + message);
    }

    public void displayNotification() {
        System.out.println("Notification ID: " + notificationId);
        System.out.println("Message: " + message);
        System.out.println("Date: " + date);
    }
}
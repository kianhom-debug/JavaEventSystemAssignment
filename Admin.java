public class Admin extends User {

    public Admin(int userId, String name, String email, String password) {
        super(userId, name, email, password);
    }

    public void createEvent() {
        System.out.println("Admin creates an event.");
    }

    public void updateEvent() {
        System.out.println("Admin updates an event.");
    }

    public void deleteEvent() {
        System.out.println("Admin deletes an event.");
    }

    public void generateReport() {
        System.out.println("Admin generates report.");
    }
}
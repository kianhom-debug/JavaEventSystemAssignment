public class Participant extends User {
    private String phoneNumber;

    public Participant(int userId, String name, String email, String password, String phoneNumber) {
        super(userId, name, email, password);
        this.phoneNumber = phoneNumber;
    }

    public void registerEvent() {
        System.out.println("Participant registered for event.");
    }

    public void cancelRegistration() {
        System.out.println("Participant cancelled registration.");
    }

    public void viewEvent() {
        System.out.println("Participant viewing events.");
    }

    public void displayParticipant() {
        displayProfile();
        System.out.println("Phone: " + phoneNumber);
    }
}
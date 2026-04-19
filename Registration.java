
public class Registration {
    private int registrationId;
    private Event event;
    private Participant participant;
    private String registrationDate;

    public Registration(int registrationId, Event event, Participant participant, String registrationDate) {
        this.registrationId = registrationId;
        this.event = event;
        this.participant = participant;
        this.registrationDate = registrationDate;
    }

    public void registerParticipant() {
        System.out.println("Registration successful!");
        participant.displayParticipant();
        event.displayEvent();
    }

    public void cancelRegistration() {
        System.out.println("Registration cancelled.");
    }

    public void viewRegistration() {
        System.out.println("Registration ID: " + registrationId);
        participant.displayParticipant();
        event.displayEvent();
        System.out.println("Date: " + registrationDate);
    }
}

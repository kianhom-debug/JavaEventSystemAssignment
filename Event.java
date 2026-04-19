public class Event {
    private int eventId;
    private String eventName;
    private String eventDate;
    private String eventTime;
    private int capacity;
    private int soldCount;

    public Event(int eventId, String eventName, String eventDate, String eventTime, int capacity) {
        this.eventId = eventId;
        this.eventName = eventName;
        this.eventDate = eventDate;
        this.eventTime = eventTime;
        this.capacity = capacity;
        this.soldCount = 0;
    }

    public boolean hasSeat() {
        return soldCount < capacity;
    }

    public void sellTicket() {
        soldCount++;
    }

    public void displayEvent() {
        System.out.println("Event ID: " + eventId);
        System.out.println("Event Name: " + eventName);
        System.out.println("Date: " + eventDate);
        System.out.println("Time: " + eventTime);
        System.out.println("Capacity: " + capacity);
        System.out.println("Seats Left: " + (capacity - soldCount));
    }

    public int getEventId() { 
        return eventId; 
    }

    public String getEventName() { 
        return eventName; 
    }

    public String getEventDate() { 
        return eventDate; 
    }

    public String getEventTime() { 
        return eventTime; 
    }

    public int getCapacity() { 
        return capacity; 
    }

    public int getSoldCount() { 
        return soldCount; 
    }

    public void setEventName(String eventName) { 
        this.eventName = eventName; 
    }

    public void setEventDate(String eventDate) { 
        this.eventDate = eventDate; 
    }

    public void setEventTime(String eventTime) { 
        this.eventTime = eventTime; 
    }
    
    public void setCapacity(int capacity) { 
        this.capacity = capacity; 
    }
}

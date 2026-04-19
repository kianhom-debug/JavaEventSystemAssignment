import java.util.Scanner;
import java.util.InputMismatchException;

public class EventManagementSystem {

    // Data storage arrays (max 50)
    static Event[] events = new Event[50];
    static int eventCount = 0;
    static Ticket[] tickets = new Ticket[50];
    static int ticketCount = 0;
    static Payment[] payments = new Payment[50];
    static int paymentCount = 0;

    // Main method - program entry point
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Add sample events
        events[eventCount++] = new Event(1, "Tech Conference", "2026-05-20", "09:00 AM", 50);
        events[eventCount++] = new Event(2, "Music Concert", "2026-06-15", "08:00 PM", 100);

        int choice = 0;

        do {
            // Display menu with blank line at top
            System.out.println("\n===== Event Management System =====");
            System.out.println("1. Create Event");
            System.out.println("2. View Events");
            System.out.println("3. Update Event");
            System.out.println("4. Delete Event");
            System.out.println("5. Buy Ticket");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            // Exception handling for invalid input
            try {
                choice = scanner.nextInt();
                scanner.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number (1-6).");
                scanner.nextLine();
                choice = 0;
                continue;
            }

            // Process user choice
            if (choice == 1) {
                createEvent(scanner);
            } else if (choice == 2) {
                viewEvents();
            } else if (choice == 3) {
                updateEvent(scanner);
            } else if (choice == 4) {
                deleteEvent(scanner);
            } else if (choice == 5) {
                buyTicket(scanner);
            } else if (choice == 6) {
                System.out.println("Exiting system...");
            } else {
                System.out.println("Invalid choice. Please enter 1-6.");
            }

        } while (choice != 6);

        scanner.close();
    }

    // Get today's date as a string in YYYY-MM-DD format
    public static String getTodayDate() {
        java.time.LocalDate today = java.time.LocalDate.now();
        return today.toString();
    }

    // Get number of days in a month (February always has 29 days)
    public static int getDaysInMonth(int month) {
        switch (month) {
            case 1:  // January
            case 3:  // March
            case 5:  // May
            case 7:  // July
            case 8:  // August
            case 10: // October
            case 12: // December
                return 31;
            case 4:  // April
            case 6:  // June
            case 9:  // September
            case 11: // November
                return 30;
            case 2:  // February
                return 29;  // Fixed to 29 days
            default:
                return 0;
        }
    }

    // Validate date format (YYYY-MM-DD) with proper day validation
    // checkPast: if true, date cannot be in the past
    public static boolean isValidDate(String date, boolean checkPast) {
        // Check format: YYYY-MM-DD (10 characters)
        if (date.length() != 10) {
            return false;
        }
        
        // Check that dashes are in the correct positions
        if (date.charAt(4) != '-' || date.charAt(7) != '-') {
            return false;
        }
        
        // Check that year, month, day are all digits
        for (int i = 0; i < date.length(); i++) {
            if (i == 4 || i == 7) {
                continue; // Skip the dash positions
            }
            if (!Character.isDigit(date.charAt(i))) {
                return false;
            }
        }
        
        // Extract year, month, day
        int year = Integer.parseInt(date.substring(0, 4));
        int month = Integer.parseInt(date.substring(5, 7));
        int day = Integer.parseInt(date.substring(8, 10));
        
        // Validate year (2000 to 2099)
        if (year < 2000 || year > 2099) {
            return false;
        }
        
        // Validate month (01 to 12)
        if (month < 1 || month > 12) {
            return false;
        }
        
        // Validate day (1 to max days in month)
        int maxDays = getDaysInMonth(month);
        if (day < 1 || day > maxDays) {
            return false;
        }
        
        // Check if date is in the past (only for create event, not for update)
        if (checkPast) {
            String today = getTodayDate();
            if (date.compareTo(today) < 0) {
                return false;  // Date is in the past
            }
        }
        
        return true;
    }
    
    // Validate time format - accepts multiple formats:
    // - 12-hour with space: "09:00 AM" or "09:00 PM"
    // - 12-hour without space: "09:00AM" or "09:00PM"
    // - 12-hour lowercase: "09:00 am" or "09:00pm"
    // - 24-hour format: "14:30"
    public static boolean isValidTime(String time) {
        // Remove all spaces for easier checking
        String trimmedTime = time.replaceAll("\\s", "");
        
        // Check for 12-hour format with AM/PM (with or without space)
        if (trimmedTime.toUpperCase().contains("AM") || trimmedTime.toUpperCase().contains("PM")) {
            
            // Find where AM/PM starts
            String upperTime = trimmedTime.toUpperCase();
            int ampmIndex = -1;
            if (upperTime.contains("AM")) {
                ampmIndex = upperTime.indexOf("AM");
            } else if (upperTime.contains("PM")) {
                ampmIndex = upperTime.indexOf("PM");
            }
            
            if (ampmIndex != 5 && ampmIndex != 6) {
                return false;
            }
            
            // Extract the time part (HH:MM)
            String timePart = trimmedTime.substring(0, ampmIndex);
            
            // Check format HH:MM (5 characters)
            if (timePart.length() != 5) {
                return false;
            }
            
            // Check colon position
            if (timePart.charAt(2) != ':') {
                return false;
            }
            
            // Check hour and minute are digits
            if (!Character.isDigit(timePart.charAt(0)) || !Character.isDigit(timePart.charAt(1)) ||
                !Character.isDigit(timePart.charAt(3)) || !Character.isDigit(timePart.charAt(4))) {
                return false;
            }
            
            // Validate hour (01 to 12)
            int hour = Integer.parseInt(timePart.substring(0, 2));
            if (hour < 1 || hour > 12) {
                return false;
            }
            
            // Validate minute (00 to 59)
            int minute = Integer.parseInt(timePart.substring(3, 5));
            if (minute < 0 || minute > 59) {
                return false;
            }
            
            return true;
        }
        
        // Check for 24-hour format (e.g., "14:30")
        if (trimmedTime.length() != 5) {
            return false;
        }
        
        // Check colon position
        if (trimmedTime.charAt(2) != ':') {
            return false;
        }
        
        // Check hour and minute are digits
        if (!Character.isDigit(trimmedTime.charAt(0)) || !Character.isDigit(trimmedTime.charAt(1)) ||
            !Character.isDigit(trimmedTime.charAt(3)) || !Character.isDigit(trimmedTime.charAt(4))) {
            return false;
        }
        
        // Validate hour (00 to 23)
        int hour = Integer.parseInt(trimmedTime.substring(0, 2));
        if (hour < 0 || hour > 23) {
            return false;
        }
        
        // Validate minute (00 to 59)
        int minute = Integer.parseInt(trimmedTime.substring(3, 5));
        if (minute < 0 || minute > 59) {
            return false;
        }
        
        return true;
    }
    
    // Standardize time format for display (convert to "HH:MM AM/PM" with uppercase)
    public static String standardizeTime(String time) {
        String trimmedTime = time.replaceAll("\\s", "");
        String upperTime = trimmedTime.toUpperCase();
        
        // Check if it's 12-hour format with AM/PM
        if (upperTime.contains("AM")) {
            int index = upperTime.indexOf("AM");
            String timePart = trimmedTime.substring(0, index);
            if (timePart.length() == 4) {
                timePart = "0" + timePart;
            }
            return timePart + " AM";
        } else if (upperTime.contains("PM")) {
            int index = upperTime.indexOf("PM");
            String timePart = trimmedTime.substring(0, index);
            if (timePart.length() == 4) {
                timePart = "0" + timePart;
            }
            return timePart + " PM";
        }
        
        return trimmedTime;
    }

    // Create a new event
    public static void createEvent(Scanner scanner) {
        try {
            System.out.print("Enter Event ID: ");
            int id = scanner.nextInt();
            scanner.nextLine();

            // Check if event ID already exists
            for (int i = 0; i < eventCount; i++) {
                if (events[i].getEventId() == id) {
                    System.out.println("==========================================");
                    System.out.println("ERROR: Event ID " + id + " already exists!");
                    System.out.println("Event with ID " + id + " is: " + events[i].getEventName());
                    System.out.println("Please use a different ID.");
                    System.out.println("==========================================");
                    return;
                }
            }

            System.out.print("Enter Event Name: ");
            String name = scanner.nextLine();

            // Get and validate date (cannot be in the past)
            String date = "";
            boolean validDate = false;
            while (!validDate) {
                System.out.print("Enter Event Date (Format: YYYY-MM-DD, e.g., 2026-05-20): ");
                date = scanner.nextLine();
                if (isValidDate(date, true)) {
                    validDate = true;
                } else {
                    System.out.println("Invalid date! Please use YYYY-MM-DD (e.g., 2026-05-20)");
                    System.out.println("Date cannot be in the past. Make sure the day is valid for that month.");
                }
            }

            // Get and validate time
            String time = "";
            boolean validTime = false;
            while (!validTime) {
                System.out.print("Enter Event Time (e.g., 09:00 AM, 09:00AM, 09:00 am, 09:00am, or 14:30): ");
                time = scanner.nextLine();
                if (isValidTime(time)) {
                    validTime = true;
                    time = standardizeTime(time);
                } else {
                    System.out.println("Invalid time format!");
                    System.out.println("Accepted formats: 09:00 AM, 09:00AM, 09:00 am, 09:00am, 14:30");
                }
            }

            System.out.print("Enter Capacity: ");
            int capacity = scanner.nextInt();

            // Check if array has space
            if (eventCount >= events.length) {
                System.out.println("Event storage is full! Maximum 50 events.");
                return;
            }

            // Create and add new event
            events[eventCount] = new Event(id, name, date, time, capacity);
            eventCount++;
            System.out.println("Event created successfully!");

        } catch (InputMismatchException e) {
            System.out.println("Invalid input! Please enter numbers where required.");
            scanner.nextLine();
        }
    }

    // View all events
    public static void viewEvents() {
        if (eventCount == 0) {
            System.out.println("No events available.");
            return;
        }

        System.out.println();
        for (int i = 0; i < eventCount; i++) {
            events[i].displayEvent();
            System.out.println("------------------");
        }
    }

    // Update an existing event
    public static void updateEvent(Scanner scanner) {
        try {
            System.out.print("Enter Event ID to update: ");
            int id = scanner.nextInt();
            scanner.nextLine();

            for (int i = 0; i < eventCount; i++) {
                if (events[i].getEventId() == id) {
                    // Update Event Name
                    System.out.print("Enter new Event Name (press Enter to keep): ");
                    String name = scanner.nextLine();
                    if (!name.isEmpty()) {
                        events[i].setEventName(name);
                    }
                    
                    // Update Date (checkPast = false for update, can keep existing past date)
                    System.out.print("Enter new Date (press Enter to keep, format YYYY-MM-DD): ");
                    String date = scanner.nextLine();
                    if (!date.isEmpty()) {
                        while (!isValidDate(date, false)) {
                            System.out.print("Invalid date! Enter Date (YYYY-MM-DD): ");
                            date = scanner.nextLine();
                        }
                        events[i].setEventDate(date);
                    }
                    
                    // Update Time
                    System.out.print("Enter new Time (press Enter to keep, e.g., 09:00 AM, 09:00AM, 14:30): ");
                    String time = scanner.nextLine();
                    if (!time.isEmpty()) {
                        while (!isValidTime(time)) {
                            System.out.print("Invalid time! Enter Time (e.g., 09:00 AM, 09:00AM, 14:30): ");
                            time = scanner.nextLine();
                        }
                        events[i].setEventTime(standardizeTime(time));
                    }
                    
                    // Update Capacity (press Enter to keep)
                    System.out.print("Enter new Capacity (press Enter to keep): ");
                    String capacityInput = scanner.nextLine();
                    if (!capacityInput.isEmpty()) {
                        int capacity = Integer.parseInt(capacityInput);
                        if (capacity > 0) {
                            events[i].setCapacity(capacity);
                        }
                    }

                    System.out.println("Event updated successfully!");
                    return;
                }
            }
            System.out.println("Event not found.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid capacity! Please enter a number.");
        } catch (Exception e) {
            System.out.println("Invalid input!");
            scanner.nextLine();
        }
    }

    // Delete an event
    public static void deleteEvent(Scanner scanner) {
        try {
            System.out.print("Enter Event ID to delete: ");
            int id = scanner.nextInt();

            for (int i = 0; i < eventCount; i++) {
                if (events[i].getEventId() == id) {
                    // Shift remaining events left
                    for (int j = i; j < eventCount - 1; j++) {
                        events[j] = events[j + 1];
                    }
                    eventCount--;
                    System.out.println("Event deleted successfully!");
                    return;
                }
            }
            System.out.println("Event not found.");
        } catch (InputMismatchException e) {
            System.out.println("Invalid input! Please enter a number.");
            scanner.nextLine();
        }
    }

    // Buy ticket for an event
    public static void buyTicket(Scanner scanner) {
        try {
            viewEvents();

            System.out.print("Select Event ID: ");
            int eventId = scanner.nextInt();

            Event selected = null;
            for (int i = 0; i < eventCount; i++) {
                if (events[i].getEventId() == eventId) {
                    selected = events[i];
                    break;
                }
            }

            if (selected == null) {
                System.out.println("Event not found!");
                return;
            }

            if (!selected.hasSeat()) {
                System.out.println("Event is full! No seats available.");
                return;
            }

            System.out.println("\nTicket Types:");
            System.out.println("1. Early Bird - RM50");
            System.out.println("2. Standard - RM100");
            System.out.println("3. VIP - RM200");
            System.out.print("Choose ticket type: ");
            int type = scanner.nextInt();

            String ticketType = "";
            double price = 0;

            if (type == 1) {
                ticketType = "Early Bird";
                price = 50;
            } else if (type == 2) {
                ticketType = "Standard";
                price = 100;
            } else if (type == 3) {
                ticketType = "VIP";
                price = 200;
            } else {
                System.out.println("Invalid ticket type!");
                return;
            }

            System.out.println("\nPayment Methods:");
            System.out.println("1. Credit Card");
            System.out.println("2. Online Banking");
            System.out.println("3. Cash");
            System.out.print("Choose payment method: ");
            int payType = scanner.nextInt();

            String payMethod = "";
            if (payType == 1) {
                payMethod = "Credit Card";
            } else if (payType == 2) {
                payMethod = "Online Banking";
            } else if (payType == 3) {
                payMethod = "Cash";
            } else {
                System.out.println("Invalid payment method!");
                return;
            }

            int ticketId = ticketCount + 1;
            Ticket ticket = new Ticket(ticketId, ticketType, price, eventId, 1);
            tickets[ticketCount] = ticket;
            ticketCount++;

            int paymentId = paymentCount + 1;
            Payment payment = new Payment(paymentId, ticketId, price, payMethod);
            payments[paymentCount] = payment;
            paymentCount++;

            if (payment.pay()) {
                selected.sellTicket();
                System.out.println("\n=== PURCHASE SUCCESS ===");
                ticket.displayTicket();
                payment.displayPayment();
            } else {
                System.out.println("Purchase failed!");
            }

        } catch (InputMismatchException e) {
            System.out.println("Invalid input! Please enter numbers where required.");
            scanner.nextLine();
        }
    }
}
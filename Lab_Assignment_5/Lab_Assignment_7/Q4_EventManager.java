import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Optional;
import java.util.Scanner;

class Event {
    private String eventName;
    private LocalDate eventDate;
    private LocalTime startTime;
    private Optional<String> venueName;

    public Event(String eventName, LocalDate eventDate, LocalTime startTime, String venueName) {
        this.eventName = eventName;
        this.eventDate = eventDate;
        this.startTime = startTime;
        this.venueName = (venueName == null || venueName.trim().isEmpty())
                ? Optional.empty()
                : Optional.of(venueName.trim());
    }

    public void displayDetails() {
        DateTimeFormatter dateFmt = DateTimeFormatter.ofPattern("dd MMM yyyy");
        DateTimeFormatter timeFmt = DateTimeFormatter.ofPattern("hh:mm a");

        // 5. Calculate the event's end time if the event lasts for two hours
        LocalTime endTime = startTime.plusHours(2);

        // 6. Use Optional<String> to handle venue name
        String venueDisplay = venueName.orElse("Venue not specified");

        System.out.println("\n=== Event Details ===");
        System.out.println("Event Name : " + eventName);
        System.out.println("Event Date : " + eventDate.format(dateFmt));
        System.out.println("Start Time : " + startTime.format(timeFmt));
        System.out.println("End Time   : " + endTime.format(timeFmt) + " (2 hours duration)");
        System.out.println("Venue      : " + venueDisplay);

        // 3 & 4. Check future/today/past and calculate days remaining
        LocalDate today = LocalDate.now();
        if (eventDate.isAfter(today)) {
            long daysRemaining = ChronoUnit.DAYS.between(today, eventDate);
            System.out.println("Schedule   : Upcoming event (in the future)");
            System.out.println("Days Left  : " + daysRemaining + " day(s) remaining");
        } else if (eventDate.isEqual(today)) {
            System.out.println("Schedule   : The event is TODAY!");
            System.out.println("Days Left  : 0 days remaining");
        } else {
            long daysAgo = ChronoUnit.DAYS.between(eventDate, today);
            System.out.println("Schedule   : Event is in the past (" + daysAgo + " day(s) ago)");
        }
    }
}

public class Q4_EventManager {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Accept an event name, event date, and start time
        System.out.print("Enter Event Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Event Date (YYYY-MM-DD): ");
        LocalDate date = LocalDate.parse(scanner.nextLine().trim());

        System.out.print("Enter Start Time (HH:MM in 24-hour format): ");
        LocalTime time = LocalTime.parse(scanner.nextLine().trim());

        System.out.print("Enter Venue Name (press Enter to skip): ");
        String venue = scanner.nextLine();

        Event event = new Event(name, date, time, venue);
        event.displayDetails();

        scanner.close();
    }
}

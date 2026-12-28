public class NotificationTest {
public static void main(String[] args) {

    NotificationService service = new NotificationService();

    service.add(new SmsNotification(
            "0241234567",
            "Your registration was successful. Welcome to the university."
    ));

    service.add(new SmsNotification(
            "0241234567",
            "This is a very long SMS message that contains more than one hundred and sixty characters so that we can test the cost calculation properly."
    ));

    service.add(new SmsNotification(
            "12345",
            "This SMS has an invalid phone number."
    ));

    service.add(new EmailNotification(
            "student@gmail.com",
            "Your examination timetable is now available."
    ));

    service.add(new EmailNotification(
            "invalidemail",
            "This email address is invalid."
    ));

    service.add(new PushNotification(
            "tok_123456789",
            "You have received a new notification."
    ));

    System.out.println("STUDENT NOTIFICATION SERVICE");
    System.out.println("================================");

    double totalCost = service.sendAll();

    System.out.println("--------------------------------");
    System.out.printf("Total Cost: GHS %.2f%n", totalCost);

    System.out.println("\nSCHEDULED NOTIFICATIONS");
    System.out.println("================================");

    service.scheduleAll("2026-12-30 10:00 AM");
}
}
// Name: Emmanuel Ameyaw | Student ID: 22437474 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "This SMS is deliberately longer than one hundred and sixty characters. It demonstrates that billing rounds up to the next complete block of one hundred and sixty characters, including any remainder."));
        service.add(new EmailNotification("student@example.com", "Your assignment is due soon."));
        service.add(new PushNotification("tok_123456789", "A new faculty notice is available."));
        service.add(new SmsNotification("12345", "Invalid number example."));
        System.out.println("Push notification is schedulable: " + (serviceIsSchedulable(new PushNotification("tok_123456789", "Push notices are not scheduled."))));
        System.out.printf("Total cost: GHS %.2f%n", service.sendAll());
        service.scheduleAll("2026-12-22 09:00");
    }
    private static boolean serviceIsSchedulable(Notification notification) { return notification instanceof Schedulable; }
}

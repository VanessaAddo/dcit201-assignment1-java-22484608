// Addo Vanessa Naa Adoley 22484608 Q4 - Abstraction
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Read the slides."));

        String longMessage = "Reminder: Remember to submit all your assignment before the due time "
                + " and don't forget the rules for the submission and the format of the files. "
                + "Also, download all the lecture slides and tutorials given.";
        service.add(new SmsNotification("0209876543", longMessage));

        service.add(new EmailNotification("mensahalex@ug.edu.gh", "Timetable update for semester 1."));

        service.add(new PushNotification("tok_9876543210", "New notification available on outlook."));

        service.add(new EmailNotification("not-an-email", "This should fail."));

        System.out.println("Sending All");
        double totalCost = service.sendAll();
        System.out.printf("Total Cost (valid only): GHS %.2f%n%n", totalCost);

        System.out.println("Scheduling All (valid + Schedulable only)");
        service.scheduleAll("2026-12-28 08:00");
    }
}
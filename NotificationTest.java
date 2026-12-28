// Name: Essar Jehu | ID: 22479983 | Q4: Abstraction
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longSms = "Reminder: DCIT 201 Assignment 1 is due this Friday at 11:59 PM on Sakai. "
                + "Please check that your GitHub repository is public, has your README.md, "
                + "and includes all four question folders before uploading.";

        service.add(new SmsNotification("0241112233", longSms));
        service.add(new EmailNotification("student@ug.edu.gh", "Lab starts at 9am sharp."));
        service.add(new PushNotification("tok_device_98765", "New lecture slides uploaded."));
        service.add(new EmailNotification("bad-email", "Should fail validation."));

        double total = service.sendAll();
        System.out.println("Total Cost: GHS " + String.format("%.2f", total));
        service.scheduleAll("2027-01-15 08:00");
    }
}
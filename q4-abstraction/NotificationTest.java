// Ampratwum Deborah Ampratwum |  22477502 | q4-abstraction

public class NotificationTest {

    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Serwaa, lectures start Monday."));
        service.add(new SmsNotification("0209876543", "a".repeat(170)));
        service.add(new EmailNotification("deborah@example.com", "Deborah, your results are now available online."));
        service.add(new PushNotification("tok_david12345", "David, the lab is open."));
        service.add(new EmailNotification("rose.example.com", "Rose, please register."));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);

        System.out.println("--- Scheduling ---");
        service.scheduleAll("2027-01-11 08:00");
    }
}
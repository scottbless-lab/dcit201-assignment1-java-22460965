
//SCOTT BLESSING YAWSON
//22460965
//QUESTION 4 SOLUTION


public class NotificationTest{
    public static void main(String[] args){
        NotificationService service = new NotificationService();
        SmsNotification sms = new SmsNotification("0241234567","Your account has been credited successfully.");

        EmailNotification email = new EmailNotification("blessingscott176@gmail.com","Welcome! Your registration was successful.");

        PushNotification push = new PushNotification("token_12345678", "You have a new notification.");

        service.add(sms);
        service.add(email);
        service.add(push);

        System.out.println("===== SENDING NOTIFICATIONS =====");
        double totalCost = service.sendAll();

        System.out.println("\nTotal Cost: GHS "
                + String.format("%.2f", totalCost));

        System.out.println("\n===== SCHEDULING NOTIFICATIONS =====");
        service.scheduleAll("2026-12-23 11:35 AM");
    }
}



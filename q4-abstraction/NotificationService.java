//SCOTT BLESSING YAWSON
//22460965
//QUESTION 4 SOLUTION
import java.util.ArrayList;
import java.util.List;
public class NotificationService{
    private List<Notification> notifications;

    public NotificationService(){
        notifications = new ArrayList<>();
    }

    public void add(Notification notification){
        notifications.add(notification);
    }

    public double sendAll(){

        double totalCost = 0.0;

        for (Notification notification : notifications) {

            System.out.println(notification.send());

            if (notification.isValidRecipient()) {
                totalCost += notification.getCost();
            }
        }

        return totalCost;
    }


    public void scheduleAll(String dateTime) {

        for (Notification notification : notifications) {

            if (notification instanceof Schedulable
                    && notification.isValidRecipient()) {

                Schedulable scheduled = (Schedulable) notification;

                System.out.println(scheduled.schedule(dateTime));
            }
        }
    }
}

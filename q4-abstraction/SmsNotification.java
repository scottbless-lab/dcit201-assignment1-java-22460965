
//SCOTT BLESSING YAWSON
//22460965
//QUESTION 4 SOLUTION
public class SmsNotification extends Notification implements Schedulable{
    public SmsNotification(String recipient, String message){
        super(recipient, message);
    }

    @Override
    public String getChannel(){
        return "SMS";
    }

    @Override
    public boolean isValidRecipient(){
        return getRecipient().matches("0\\d{9}");
    }
    @Override
    public double getCost(){
        int characters = getMessage().length();
        int units = (characters + 159) / 160;
        return units * 0.05;
    }

    @Override
    public String schedule(String dateTime){
        if (!isValidRecipient()){
            return "SMS scheduling failed: Invalid recipient.";
        }
        return "SMS scheduled for " + getRecipient() + " at " + dateTime;
    }

}


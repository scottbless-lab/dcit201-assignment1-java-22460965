
//SCOTT BLESSING YAWSON
//22460965
//QUESTION 4 SOLUTION
public class PushNotification extends Notification{
    public PushNotification(String recipient, String message){
        super(recipient, message);
    }

    @Override
    public String getChannel(){
        return "Push Notification";
    }

    @Override
    public boolean isValidRecipient(){

        String token = getRecipient();

        return token.startsWith("token_")
                && token.length() >= 12;
    }

    @Override
    public double getCost() {
        return 0.0;
    }
}

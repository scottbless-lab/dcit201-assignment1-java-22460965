//SCOTT BLESSING YAWSON
//22460965
//QUESTION 1 SOLUTION
public class MoMoWallet{
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount ;
    public static final double DAILY_LIMIT = 5000.0;

public MoMoWallet( String ownerName,String phoneNumber,String pin){
    this.ownerName = ownerName;
    if (!phoneNumber.startsWith("0") || phoneNumber.length() != 10 ){
        throw new IllegalArgumentException("The phone number must be equal to 10 digit and must start with 0!");
    }
     this.phoneNumber = phoneNumber;
    if (pin.length() != 4){
        throw new IllegalArgumentException("The PIN must have exactly 4 digits");
    }
    this.pin = pin;
}

public boolean deposit(double amount){
   if (amount <= 0 ){
    return false;
   }

   balance = balance + amount;
   transactionCount ++;
    return true;
}

public boolean withdraw(double amount,String pin){
    if (!this.pin.equals(pin)){
        return false;
    }

    if(amount <= 0){
        return false;
    }

    if(amount > balance){
        return false;
    }

    if (withdrawnToday + amount > DAILY_LIMIT){
        return false;
    }

    balance = balance - amount;
    withdrawnToday = withdrawnToday + amount;
    transactionCount ++;
    return true;
}

public boolean transfer(MoMoWallet to, double amount, String pin) {

    if (to == null || to == this) {
        return false;
    }

    if (!this.pin.equals(pin)) {
        return false;
    }

    if (amount <= 0 || amount > balance) {
        return false;
    }

    if (withdrawnToday + amount > DAILY_LIMIT) {
        return false;
    }

    balance -= amount;
    withdrawnToday += amount;
    transactionCount++;

    to.balance += amount;
    to.transactionCount++;

    return true;
}


public boolean changePin(String oldPin, String newPin) {
    if (oldPin == null || newPin == null) {
            return false;
        }
     if (!this.pin.equals(oldPin)) {
            return false;
        }
        if (!newPin.matches("\\d{4}")) {
            return false;
        }
        this.pin = newPin;
        return true;
    }

public String getOwnerName(){
    return ownerName;
}
public String getPhoneNumber(){
    return phoneNumber;
}

public double getBalance(){
    return balance;
}

public int getTransactionCount(){
    return transactionCount;
}

public String getMaskedPhone() {
    return phoneNumber.substring(0,3) + "****" + phoneNumber.substring(7);
}

@Override
public String toString() {
    return ownerName + " (" + getMaskedPhone() + "): GHS "+ String.format("%.2f", balance);
}




}


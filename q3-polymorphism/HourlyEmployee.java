//SCOTT BLESSING YAWSON
//22460965
//QUESTION 3 SOLUTION
public class HourlyEmployee extends Employee{
    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String staffID,double hourlyRate, double hoursWorked){
        super(name, staffID, hoursWorked);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculatePay(){
        if(hoursWorked > 160){
            double normalPayReceive = 160 * hourlyRate;
            double extraTimeHour = hoursWorked - 160;
            double extraTimePay = extraTimeHour*hourlyRate*1.5;
            return normalPayReceive + extraTimePay;
        }
        else{
            return hourlyRate * hoursWorked;
        }
    }

    @Override
    public String getRole() {
        return "Hourly Employee";
    }

    public double getHoursWorked() {
        return hoursWorked;
    }
}
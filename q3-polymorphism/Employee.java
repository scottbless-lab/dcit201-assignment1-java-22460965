//SCOTT BLESSING YAWSON
//22460965
//QUESTION 3 SOLUTION

public class Employee {
    private String name;
    private String staffID;
    private double monthlySalary;


    public Employee( String name,String staffID,double monthlySalary){
        this.name = name;
        this.staffID = staffID;
        this.monthlySalary = monthlySalary;
    }

    public String getName(){
        return name;
    }

    public String getStaffID(){
        return staffID;
    }

    public double calculatePay(){
        return monthlySalary;
    }

    public String getRole(){
        return "Salaried Employee";
    }


    @Override
    public String toString(){
        return "Staff ID: " + getStaffID() + "\nName: " + getName() + "\nRole: " + getRole() + "\nPay: GHS " + calculatePay();
    }



}


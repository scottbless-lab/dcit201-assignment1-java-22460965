//SCOTT BLESSING YAWSON
//22460965
//QUESTION 3 SOLUTION
public class CommissionEmployee extends Employee{
    private double baseSalary;
    private double totalSales;
    private double commissionRate;


    public CommissionEmployee(String name,String staffID,double monthlySalary,double baseSalary,double totalSales ,double commissionRate){
        super(name, staffID, monthlySalary);
        this.baseSalary = baseSalary;
        this.totalSales = totalSales;
        this.commissionRate = commissionRate;

    }
    @Override
    public double calculatePay(){
        return super.calculatePay() + (totalSales * commissionRate);
    }


    public double getSalesTotal() {
        return totalSales;
    }

    @Override
    public String getRole() {
        return "Commission Employee";
    }
}
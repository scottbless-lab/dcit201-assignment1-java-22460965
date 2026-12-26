//SCOTT BLESSING YAWSON
//22460965
//QUESTION 3 SOLUTION

public class Payroll {
    public static double totalPayroll(Employee[] staff) {

        double total = 0;
        for (Employee e : staff) {
            total += e.calculatePay();
        }
        return total;
    }


    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10;
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * (percent / 100);
    }



    public static void describe(Employee e) {
        if(e instanceof HourlyEmployee h) {
            System.out.println(e.getName() +
                    " worked " + h.getHoursWorked() + " hours.");

        } else if (e instanceof CommissionEmployee c) {
            System.out.println(e.getName() +
                    " made sales of GHS " + c.getSalesTotal());

        } else if (e instanceof Intern) {
            System.out.println(e.getName() +" is on a fixed stipend.");
        }
        else {
            System.out.println(e.getName() +" is a salaried employee.");
        }
    }
}

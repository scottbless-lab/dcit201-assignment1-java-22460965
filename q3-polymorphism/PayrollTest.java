//SCOTT BLESSING YAWSON
//22460965
//QUESTION 3 SOLUTION

public class PayrollTest {
    public static void main(String[] args) {
        Employee emp1 = new Employee("Blessing Scott", "EMPLY001", 7560 );

        Employee emp2 = new HourlyEmployee("Mary Jackson", "EMPLY002", 20, 150);

        Employee emp3 = new CommissionEmployee("Kofi Antwi", "EMPLY013", 1340.00, 5800.00, 1200.00,0.90);

        Employee emp4 = new Intern("Ben Bright", "EMPLY014");

        Employee[] staff = {emp1, emp2, emp3, emp4};

        System.out.println("========== EMPLOYEE PAYROLL ==========");

        for (Employee employee : staff) {

            System.out.println(employee);
            System.out.println("--------------------------------");
        }

        System.out.println("Total Payroll: GHS " +
                Payroll.totalPayroll(staff));

        System.out.println("\n========== BONUS CALCULATIONS ==========");
        System.out.println("10% Bonus for Blessing: GHS " +
                Payroll.calculateBonus(emp1));

        System.out.println("15% Bonus for Blessing: GHS " +
                Payroll.calculateBonus(emp1, 15));
        System.out.println("\n========== EMPLOYEE DESCRIPTIONS ==========");

        for (Employee employee : staff) {

            Payroll.describe(employee);
        }
    }
}

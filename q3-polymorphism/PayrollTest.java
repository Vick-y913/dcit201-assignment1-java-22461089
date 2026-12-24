// Name: Adzinyo Victoria
// Student ID: 22461089
// Question 3

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Akosua Owusu", "S001", 4000),
            new HourlyEmployee("Yaw Asante", "H001", 20, 170),
            new CommissionEmployee("Efua Sam", "C001", 1500, 20000, 0.05),
            new Intern("Kwame Addo", "I001")
        };

        for (Employee e : staff) {
            System.out.println(e); // calls toString()
        }

        System.out.println("Total payroll: GHS " + String.format("%.2f", Payroll.totalPayroll(staff)));
        System.out.println("Bonus for " + staff[0].getName() + " (10%): GHS "
                + String.format("%.2f", Payroll.calculateBonus(staff[0])));
        System.out.println("Bonus for " + staff[0].getName() + " (15%): GHS "
                + String.format("%.2f", Payroll.calculateBonus(staff[0], 15)));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }

        // Extra check: exactly 160 hours means no overtime
        System.out.println(new HourlyEmployee("Esi Quaye", "H002", 20, 160));
    }
}

// Name: Adzinyo Victoria
// Student ID: 22461089
// Question 3

public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee e : staff) {
            total += e.calculatePay();
        }
        return total;
    }

    // Overload 1: default bonus of 10%
    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10);
    }

    // Overload 2: percent is given as a whole number, e.g. 15 means 15%
    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return h.getName() + " worked " + h.getHoursWorked() + " hours.";
        } else if (e instanceof CommissionEmployee c) {
            return c.getName() + " sold goods worth GHS "
                    + String.format("%.2f", c.getSalesTotal()) + ".";
        }
        return e.getName() + " is on a fixed amount.";
    }
}

// Name: Essar Jehu | ID: 22479983 22479983 ] | Q3: Polymorphism
public class Payroll {

    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee employee : staff) {
            total = total + employee.calculatePay();
        }
        return total;
    }

    public static double calculateBonus(Employee employee) {
        return calculateBonus(employee, 10);
    }

    public static double calculateBonus(Employee employee, double percent) {
        return employee.calculatePay() * (percent / 100);
    }

    public static String describe(Employee employee) {
        if (employee instanceof HourlyEmployee hourly) {
            return hourly.getName() + " worked " + hourly.getHoursWorked() + " hours.";
        } else if (employee instanceof CommissionEmployee commission) {
            String sales = String.format("%.2f", commission.getSalesTotal());
            return commission.getName() + " made GHS " + sales + " in sales.";
        } else {
            return employee.getName() + " is on a fixed amount.";
        }
    }
}
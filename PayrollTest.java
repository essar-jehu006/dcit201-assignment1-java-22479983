// Name: Essar Jehu | ID: 22479983 | Q3: Polymorphism

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Miracle Kusi", "STF01", 6500),
            new HourlyEmployee("Ellis Quartey", "STF02", 40, 175),
            new CommissionEmployee("Divine Baiden", "STF03", 2500, 20000, 0.05),
            new Intern("Cahrity Dzatse", "INT04")
        };

        for (Employee employee : staff) {
            System.out.println(employee);
            System.out.println("  " + Payroll.describe(employee));
        }

        double total = Payroll.totalPayroll(staff);
        double defaultBonus = Payroll.calculateBonus(staff[0]);
        double customBonus = Payroll.calculateBonus(staff[0], 15);

        System.out.println("Total Payroll: GHS " + String.format("%.2f", total));
        System.out.println("Bonus (default 10%): GHS " + String.format("%.2f", defaultBonus));
        System.out.println("Bonus (custom 15%): GHS " + String.format("%.2f", customBonus));
    }
}

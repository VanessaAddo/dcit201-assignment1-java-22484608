//Addo Vanessa Naa Adoley 22484608 Q3 - Polymorphism

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
                new Employee("Faith Agyei", "STF-001", 5500.0),
                new HourlyEmployee("Gladys Adu", "STF-002", 30.0, 175.0),
                new CommissionEmployee("Max Edwards", "STF-003", 2000.0, 14000.0, 0.05),
                new Intern("Fredrick Addison", "STF-004")
        };

        for (Employee e : staff) {
            System.out.println(e);
            System.out.println(Payroll.describe(e));
            System.out.println();
        }

        System.out.printf("Total Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        Employee sample = staff[0];
        System.out.printf("Bonus (default 10%%) for %s: GHS %.2f%n",
                sample.getName(), Payroll.calculateBonus(sample));
        System.out.printf("Bonus (15%%) for %s: GHS %.2f%n",
                sample.getName(), Payroll.calculateBonus(sample, 15.0));
    }
}

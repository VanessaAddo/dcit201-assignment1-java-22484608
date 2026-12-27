// Addo Vanessa Naa Adoley 22484608  Q3 - Polymorphism

public class HourlyEmployee extends Employee {
    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0.0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public double calculatePay() {
        if (hoursWorked <= 160) {
            return hoursWorked * hourlyRate;
        }
        double regularPay = 160 * hourlyRate;
        double overtimeHours = hoursWorked - 160;
        double overtimePay = overtimeHours * (hourlyRate * 1.5);
        return regularPay + overtimePay;
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}

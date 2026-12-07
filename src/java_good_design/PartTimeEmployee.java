package java_good_design;

public class PartTimeEmployee extends Employee {
    private static final double TAX_RATE = 0.05;
    private static final double BONUS_RATE = 0.05;

    private final double hourlyRate;
    private final int hoursWorked;

    public PartTimeEmployee(String name, double hourlyRate, int hoursWorked,
                            int rating) {
        super(name, rating);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public String getEmployeeType() {
        return "PARTTIME";
    }

    @Override
    public double calculateMonthlySalary() {
        return hourlyRate * hoursWorked;
    }

    @Override
    public double calculateTax() {
        return calculateMonthlySalary() * TAX_RATE;
    }

    @Override
    public double calculateBonus() {
        return calculateMonthlySalary() * BONUS_RATE * getRatingMultiplier();
    }
}

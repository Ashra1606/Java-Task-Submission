package java_good_design;

public class FullTimeEmployee extends Employee {
    private static final double LOWER_TAX_RATE = 0.10;
    private static final double HIGHER_TAX_RATE = 0.20;
    private static final double HIGHER_TAX_THRESHOLD = 4000.0;
    private static final double BONUS_RATE = 0.10;

    private final double annualSalary;

    public FullTimeEmployee(String name, double annualSalary, int rating) {
        super(name, rating);
        this.annualSalary = annualSalary;
    }

    @Override
    public String getEmployeeType() {
        return "FULLTIME";
    }

    @Override
    public double calculateMonthlySalary() {
        return annualSalary / 12.0;
    }

    @Override
    public double calculateTax() {
        double salary = calculateMonthlySalary();
        return salary > HIGHER_TAX_THRESHOLD
                ? salary * HIGHER_TAX_RATE
                : salary * LOWER_TAX_RATE;
    }

    @Override
    public double calculateBonus() {
        return calculateMonthlySalary() * BONUS_RATE * getRatingMultiplier();
    }
}

package java_good_design;

public abstract class Employee {
    private final String name;
    private final int performanceRating;

    protected Employee(String name, int performanceRating) {
        if (performanceRating < 1 || performanceRating > 5) {
            throw new IllegalArgumentException("Performance rating must be from 1 to 5");
        }
        this.name = name;
        this.performanceRating = performanceRating;
    }

    public final String getName() {
        return name;
    }

    public final int getPerformanceRating() {
        return performanceRating;
    }

    public abstract String getEmployeeType();

    public abstract double calculateMonthlySalary();

    public abstract double calculateTax();

    public abstract double calculateBonus();

    public final double calculateNetPay() {
        return calculateMonthlySalary() - calculateTax() + calculateBonus();
    }

    protected final double getRatingMultiplier() {
        return performanceRating / 3.0;
    }
}

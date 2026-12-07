package java_good_design;

public class ContractorEmployee extends Employee {
    private static final double TAX_RATE = 0.08;

    private final double dailyRate;
    private final int daysWorked;

    public ContractorEmployee(String name, double dailyRate, int daysWorked,
                              int rating) {
        super(name, rating);
        this.dailyRate = dailyRate;
        this.daysWorked = daysWorked;
    }

    @Override
    public String getEmployeeType() {
        return "CONTRACTOR";
    }

    @Override
    public double calculateMonthlySalary() {
        return dailyRate * daysWorked;
    }

    @Override
    public double calculateTax() {
        return calculateMonthlySalary() * TAX_RATE;
    }

    @Override
    public double calculateBonus() {
        return 0;
    }
}

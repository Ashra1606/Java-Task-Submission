package java_good_design;

import java.util.List;

public class PayrollProcessor {
    public void printReport(List<Employee> employees) {
        System.out.println("========================================");
        System.out.println("          MONTHLY PAYROLL REPORT        ");
        System.out.println("========================================");

        double totalCost = 0;
        for (Employee employee : employees) {
            System.out.println("Name   : " + employee.getName());
            System.out.println("Type   : " + employee.getEmployeeType());
            System.out.println("Rating : " + employee.getPerformanceRating());
            System.out.printf("Salary : %.2f%n", employee.calculateMonthlySalary());
            System.out.printf("Tax    : %.2f%n", employee.calculateTax());
            System.out.printf("Bonus  : %.2f%n", employee.calculateBonus());
            System.out.printf("Net Pay: %.2f%n", employee.calculateNetPay());
            System.out.println("----------------------------------------");
            totalCost += employee.calculateNetPay();
        }

        System.out.printf("Total Monthly Payroll Cost: %.2f%n", totalCost);
        System.out.println("========================================");
    }
}

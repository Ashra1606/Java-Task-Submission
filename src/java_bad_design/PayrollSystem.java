package java_bad_design;

/*
 * Exercise answers
 *
 * Part 1
 * 1. FULLTIME stores an annual salary; PARTTIME stores an hourly rate. The
 *    values have different units.
 * 2. Renaming FULLTIME requires changing three comparisons in
 *    calculateMonthlySalary, calculateTax, and calculateBonus.
 * 3. The four arrays each have capacity 10, set by their initializers. An
 *    eleventh addEmployee call throws ArrayIndexOutOfBoundsException before
 *    employeeCount is incremented.
 * 4. Yes. Setting employeeCount to -99 makes the report loops skip all
 *    employees and print a zero total; a later addEmployee uses a negative
 *    array index and throws ArrayIndexOutOfBoundsException.
 * 5. Alice: 72,000 / 12 = 6,000 gross; 6,000 * 20% = 1,200 tax;
 *    6,000 * 10% = 600 bonus; 6,000 - 1,200 + 600 = 5,400 net.
 *
 * Part 2 reflections
 * A. Contractor handling touches three calculation branches. The repeated
 *    type checks and branches are the duplication.
 * B. A rating requires changes to the array declaration, addEmployee's
 *    signature and storage, calculateBonus, and every addEmployee call.
 *    Missing any one of these updates can cause inconsistent data or pay.
 *
 * Part 3
 * 1. class (employee object)  2. encapsulation  3. DRY
 * 4. Open/Closed Principle    5. abstract class / interface
 * 6. abstract                 7. polymorphism
 * 8. magic numbers            9. Single Responsibility Principle
 * 10. objects and instance fields
 *
 * Part 4 design
 * Employee is an abstract base class declaring calculateMonthlySalary(),
 * calculateTax(), and calculateBonus(); each concrete employee class
 * overrides them. calculateNetPay() is concrete in Employee because its
 * formula is shared. PayrollProcessor receives a List<Employee> and prints
 * the report. Each employee object owns its private fields, including rating.
 */
public class PayrollSystem {

    public static String[] employeeNames = new String[10];
    public static String[] employeeTypes = new String[10];
    public static double[] rateOrSalary = new double[10];
    public static int[] workUnits = new int[10];
    public static int[] performanceRating = new int[10];
    public static int employeeCount = 0;

    public static void addEmployee(String name, String type, double rate,
                                   int units, int rating) {
        employeeNames[employeeCount] = name;
        employeeTypes[employeeCount] = type;
        rateOrSalary[employeeCount] = rate;
        workUnits[employeeCount] = units;
        performanceRating[employeeCount] = rating;
        employeeCount++;
    }

    public static double calculateMonthlySalary(int i) {
        if (employeeTypes[i].equals("FULLTIME")) {
            return rateOrSalary[i] / 12.0;
        } else if (employeeTypes[i].equals("PARTTIME")) {
            return rateOrSalary[i] * workUnits[i];
        } else if (employeeTypes[i].equals("CONTRACTOR")) {
            return rateOrSalary[i] * workUnits[i];
        }
        return 0;
    }

    public static double calculateTax(int i) {
        double salary = calculateMonthlySalary(i);
        if (employeeTypes[i].equals("FULLTIME")) {
            return salary > 4000 ? salary * 0.20 : salary * 0.10;
        } else if (employeeTypes[i].equals("PARTTIME")) {
            return salary * 0.05;
        } else if (employeeTypes[i].equals("CONTRACTOR")) {
            return salary * 0.08;
        }
        return 0;
    }

    public static double calculateBonus(int i) {
        double salary = calculateMonthlySalary(i);
        double bonus;
        if (employeeTypes[i].equals("FULLTIME")) {
            bonus = salary * 0.10;
        } else if (employeeTypes[i].equals("PARTTIME")) {
            bonus = salary * 0.05;
        } else if (employeeTypes[i].equals("CONTRACTOR")) {
            bonus = 0;
        } else {
            return 0;
        }
        return bonus * (performanceRating[i] / 3.0);
    }

    public static double calculateNetPay(int i) {
        return calculateMonthlySalary(i) - calculateTax(i) + calculateBonus(i);
    }

    public static void printReport() {
        System.out.println("========================================");
        System.out.println("          MONTHLY PAYROLL REPORT        ");
        System.out.println("========================================");

        for (int i = 0; i < employeeCount; i++) {
            System.out.println("Name   : " + employeeNames[i]);
            System.out.println("Type   : " + employeeTypes[i]);
            System.out.println("Rating : " + performanceRating[i]);
            System.out.printf("Salary : %.2f%n", calculateMonthlySalary(i));
            System.out.printf("Tax    : %.2f%n", calculateTax(i));
            System.out.printf("Bonus  : %.2f%n", calculateBonus(i));
            System.out.printf("Net Pay: %.2f%n", calculateNetPay(i));
            System.out.println("----------------------------------------");
        }

        double totalCost = 0;
        for (int i = 0; i < employeeCount; i++) {
            totalCost += calculateNetPay(i);
        }
        System.out.printf("Total Monthly Payroll Cost: %.2f%n", totalCost);
        System.out.println("========================================");
    }

    public static void main(String[] args) {
        addEmployee("Alice Johnson", "FULLTIME", 72000, 0, 3);
        addEmployee("Carol White", "FULLTIME", 54000, 0, 3);
        addEmployee("Bob Smith", "PARTTIME", 25.0, 80, 3);
        addEmployee("David Lee", "PARTTIME", 18.0, 60, 3);
        addEmployee("Eve Torres", "CONTRACTOR", 350.0, 20, 3);
        printReport();
    }
}

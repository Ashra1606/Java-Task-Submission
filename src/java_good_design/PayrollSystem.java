package java_good_design;

import java.util.ArrayList;
import java.util.List;

public class PayrollSystem {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new FullTimeEmployee("Alice Johnson", 72000, 3));
        employees.add(new FullTimeEmployee("Carol White", 54000, 3));
        employees.add(new PartTimeEmployee("Bob Smith", 25.0, 80, 3));
        employees.add(new PartTimeEmployee("David Lee", 18.0, 60, 3));
        employees.add(new ContractorEmployee("Eve Torres", 350.0, 20, 3));

        new PayrollProcessor().printReport(employees);
    }
}

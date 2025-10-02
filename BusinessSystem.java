import java.util.*;

public class BusinessSystem {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Manager(1, "Alice", 5000, 2000));
        employees.add(new SalesPerson(2, "Bob", 4000, 1500));
        employees.add(new Intern(3, "Charlie", 0));

        for (Employee e : employees) {
            e.displayInfo();
            System.out.println("Total Salary: " + e.calculateSalary());
            if (e instanceof Manager) {
                System.out.println("Role: Manager");
            } else if (e instanceof SalesPerson) {
                System.out.println("Role: SalesPerson");
            } else if (e instanceof Intern) {
                System.out.println("Role: Intern");
            }
            System.out.println("-----");
        }

        System.out.println("Total Employees Created: " + Employee.getEmployeeCount());
    }
}

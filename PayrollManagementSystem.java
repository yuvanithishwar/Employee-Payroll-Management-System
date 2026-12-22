import java.util.ArrayList;
import java.util.Scanner;
public class PayrollManagementSystem {
    private static final Scanner sc = new Scanner(System.in);
    private static final PayrollManager payroll = new PayrollManager();
    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== EMPLOYEE PAYROLL MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee by ID");
            System.out.println("4. Generate Payslip");
            System.out.println("5. Payroll Summary");
            System.out.println("6. Exit");
            choice = readInt("Enter your choice: ", 1, 6);
            switch (choice) {
                case 1: addEmployee(); break;
                case 2: payroll.displayAllEmployees(); break;
                case 3: searchEmployee(); break;
                case 4: generatePayslip(); break;
                case 5: payroll.displaySummary(); break;
                case 6: System.out.println("Thank you for using the system."); break;
            }
        } while (choice != 6);

        sc.close();
    }
    private static void addEmployee() {
        System.out.println("\n--- Add Employee ---");
        String id = readText("Enter employee ID: ");
        if (payroll.findEmployee(id) != null) {
            System.out.println("Employee ID already exists.");
            return;
        }
        String name = readText("Enter employee name: ");
        String department = readText("Enter department: ");
        System.out.println("1. Full-Time Employee");
        System.out.println("2. Part-Time Employee");
        System.out.println("3. Contract Employee");
        int type = readInt("Select employee type: ", 1, 3);
        Employee employee;
        if (type == 1) {
            double basic = readDouble("Enter basic salary: ", 0.01);
            double allowance = readDouble("Enter allowance: ", 0);
            double gross = basic + allowance;
            double deduction = readDeduction(gross);
            employee = new FullTimeEmployee(id, name, department, basic, allowance, deduction);
        } else if (type == 2) {
            double rate = readDouble("Enter hourly rate: ", 0.01);
            double hours = readDouble("Enter hours worked: ", 0.01);
            double gross = rate * hours;
            double deduction = readDeduction(gross);
            employee = new PartTimeEmployee(id, name, department, rate, hours, deduction);
        } else {
            double amount = readDouble("Enter contract amount: ", 0.01);
            double deduction = readDeduction(amount);
            employee = new ContractEmployee(id, name, department, amount, deduction);
        }
        payroll.addEmployee(employee);
        System.out.println("Employee added successfully.");
    }
    private static void searchEmployee() {
        String id = readText("Enter employee ID to search: ");
        Employee employee = payroll.findEmployee(id);
        if (employee == null) {
            System.out.println("Employee not found.");
        } else {
            employee.displayDetails();
        }
    }
    private static void generatePayslip() {
        String id = readText("Enter employee ID for payslip: ");
        Employee employee = payroll.findEmployee(id);
        if (employee == null) {
            System.out.println("Employee not found.");
        } else {
            employee.displayPayslip();
        }
    }
    private static String readText(String message) {
        while (true) {
            System.out.print(message);
            String value = sc.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("This field cannot be empty.");
        }
    }
    private static int readInt(String message, int min, int max) {
        while (true) {
            System.out.print(message);
            try {
                int value = Integer.parseInt(sc.nextLine().trim());
                if (value >= min && value <= max) return value;
            } catch (NumberFormatException e) {
            }
            System.out.println("Please enter a number from " + min + " to " + max + ".");
        }
    }
    private static double readDouble(String message, double minimum) {
        while (true) {
            System.out.print(message);
            try {
                double value = Double.parseDouble(sc.nextLine().trim());
                if (Double.isFinite(value) && value >= minimum) return value;
            } catch (NumberFormatException e) {
            }
            System.out.println("Enter a valid number greater than or equal to " + minimum + ".");
        }
    }
    private static double readDeduction(double grossSalary) {
        while (true) {
            double deduction = readDouble("Enter deduction: ", 0);
            if (deduction <= grossSalary) return deduction;
            System.out.println("Deduction cannot be greater than gross salary.");
        }
    }
}

abstract class Employee {
    private String id;
    private String name;
    private String department;
    private double deduction;
    public Employee(String id, String name, String department, double deduction) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.deduction = deduction;
    }
    public String getId() { return id; }
    public double getDeduction() { return deduction; }
    public abstract String getEmployeeType();
    public abstract double calculateGrossSalary();
    public double calculateNetSalary() {
        return calculateGrossSalary() - deduction;
    }
    public void displayDetails() {
        System.out.println("\nEmployee ID   : " + id);
        System.out.println("Name          : " + name);
        System.out.println("Department    : " + department);
        System.out.println("Employee Type : " + getEmployeeType());
        System.out.printf("Gross Salary  : %.2f%n", calculateGrossSalary());
        System.out.printf("Deduction     : %.2f%n", deduction);
        System.out.printf("Net Salary    : %.2f%n", calculateNetSalary());
    }

    public void displayPayslip() {
        System.out.println("\n=============== EMPLOYEE PAYSLIP ===============");
        displayDetails();
        System.out.println("================================================");
    }
}
class FullTimeEmployee extends Employee {
    private double basicSalary;
    private double allowance;
    public FullTimeEmployee(String id, String name, String department,
                            double basicSalary, double allowance, double deduction) {
        super(id, name, department, deduction);
        this.basicSalary = basicSalary;
        this.allowance = allowance;
    }
    @Override
    public String getEmployeeType() { return "Full-Time"; }
    @Override
    public double calculateGrossSalary() { return basicSalary + allowance; }
}
class PartTimeEmployee extends Employee {
    private double hourlyRate;
    private double hoursWorked;
    public PartTimeEmployee(String id, String name, String department,
                            double hourlyRate, double hoursWorked, double deduction) {
        super(id, name, department, deduction);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }
    @Override
    public String getEmployeeType() { return "Part-Time"; }

    @Override
    public double calculateGrossSalary() { return hourlyRate * hoursWorked; }
}
class ContractEmployee extends Employee {
    private double contractAmount;
    public ContractEmployee(String id, String name, String department,
                            double contractAmount, double deduction) {
        super(id, name, department, deduction);
        this.contractAmount = contractAmount;
    }
    @Override
    public String getEmployeeType() { return "Contract"; }
    @Override
    public double calculateGrossSalary() { return contractAmount; }
}
class PayrollManager {
    private ArrayList<Employee> employees = new ArrayList<>();
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }
    public Employee findEmployee(String id) {
        for (Employee employee : employees) {
            if (employee.getId().equalsIgnoreCase(id)) return employee;
        }
        return null;
    }
    public void displayAllEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employees have been added.");
            return;
        }
        for (Employee employee : employees) {
            employee.displayDetails();
            System.out.println("------------------------------------------------");
        }
    }
    public void displaySummary() {
        if (employees.isEmpty()) {
            System.out.println("No employee records available for summary.");
            return;
        }
        double grossTotal = 0;
        double deductionTotal = 0;
        double netTotal = 0;
        for (Employee employee : employees) {
            grossTotal += employee.calculateGrossSalary();
            deductionTotal += employee.getDeduction();
            netTotal += employee.calculateNetSalary();
        }
        System.out.println("\n=============== PAYROLL SUMMARY ===============");
        System.out.println("Number of employees : " + employees.size());
        System.out.printf("Total gross salary  : %.2f%n", grossTotal);
        System.out.printf("Total deductions    : %.2f%n", deductionTotal);
        System.out.printf("Total net salary    : %.2f%n", netTotal);
        System.out.println("================================================");
    }
}

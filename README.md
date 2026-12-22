# Employee Payroll Management System

## Project objective
A beginner-level Core Java console application that stores employee details and calculates gross salary, deductions, and net salary for three employee categories.

## Features
1. Add a Full-Time, Part-Time, or Contract employee.
2. View all employees.
3. Search for an employee by ID.
4. Generate an individual payslip.
5. Display a payroll summary.

## Salary rules used in this demonstration
- Full-Time: Gross Salary = Basic Salary + Allowance
- Part-Time: Gross Salary = Hourly Rate x Hours Worked
- Contract: Gross Salary = Fixed Contract Amount
- All types: Net Salary = Gross Salary - Deduction

The amounts entered are assumed to be in INR. These are sample project rules, not official tax or payroll advice.

## Java concepts demonstrated
- Class and object: employee objects are created from the employee classes.
- Encapsulation: employee fields are private.
- Inheritance: FullTimeEmployee, PartTimeEmployee, and ContractEmployee extend Employee.
- Abstraction: Employee is an abstract class.
- Method overriding: each employee type overrides calculateGrossSalary() and getEmployeeType().
- Runtime polymorphism: PayrollManager stores different employee objects using an ArrayList<Employee>.
- Exception handling: invalid numeric input is handled using try-catch.
- ArrayList: stores employee records while the program is running.

## How to compile and run
1. Install a JDK.
2. Open a terminal in the folder containing `PayrollManagementSystem.java`.
3. Compile:

   ```bash
   javac PayrollManagementSystem.java
   ```

4. Run:

   ```bash
   java PayrollManagementSystem
   ```

The project uses one Java source file for easy execution. It contains separate classes for the main program, employee types, and payroll management.

## Sample test cases
| Test | Input / action | Expected result |
|---|---|---|
| 1 | Add a Full-Time employee with basic salary 30000, allowance 5000, deduction 2000 | Gross = 35000; Net = 33000 |
| 2 | Add a Part-Time employee with hourly rate 200, hours 40, deduction 500 | Gross = 8000; Net = 7500 |
| 3 | Add a Contract employee with contract amount 15000, deduction 1000 | Gross = 15000; Net = 14000 |
| 4 | Add another employee using an existing employee ID | Duplicate ID is rejected |
| 5 | Enter a negative salary or non-numeric amount | Input is rejected and requested again |
| 6 | Enter a deduction greater than gross salary | Deduction is rejected and requested again |
| 7 | Search using an unknown employee ID | “Employee not found” is displayed |

## Scope and limitations
- Employee details are stored in an ArrayList only while the program is running. Data is cleared when the application exits.
- The payroll summary totals the employee records currently entered; it does not maintain historical monthly records.
- No database, GUI, tax rules, login, or real payment processing is included.

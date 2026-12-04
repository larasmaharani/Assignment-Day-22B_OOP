package org.example.payroll;

public class Main {
    public static void main(String[] args) {
        Employee emp = new Employee("E01", "Alice", 5000.0);

        System.out.println(emp.calculateTotalSalary());
        System.out.println(emp.getEmployeeDetails());

        Manager mgr = new Manager("M01", "Bob", 8000.0, 2000.0);
        System.out.println(mgr.calculateTotalSalary());

        System.out.println(mgr.getEmployeeDetails());

        mgr.setBonus(-500.0);
        System.out.println(mgr.getBonus());
    }
}

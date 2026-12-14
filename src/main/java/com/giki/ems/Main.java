package com.giki.ems;

/**
 * CLI entry point demonstrating Employee Management System calculations.
 */
public class Main {
    public static void main(String[] args) {
        Employee emp1 = new Employee("Zohaib Malik", 80_000.0);
        Employee emp2 = new Employee("Ayesha Khan", 120_000.0);

        printSummary(emp1);
        printSummary(emp2);
    }

    private static void printSummary(Employee emp) {
        System.out.printf("Employee: %-15s | Monthly: Rs. %,.2f | Annual: Rs. %,.2f | Bonus: Rs. %,.2f%n",
                emp.getName(),
                emp.getMonthlySalary(),
                emp.calculateAnnualSalary(),
                emp.calculateBonus());
    }
}

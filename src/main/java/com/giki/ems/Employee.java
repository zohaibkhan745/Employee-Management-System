package com.giki.ems;

/**
 * Represents an employee record with monthly salary validation,
 * annual salary computation, and tier-based bonus calculation.
 */
public class Employee {

    public static final double BONUS_THRESHOLD = 100_000.0;
    public static final double LOWER_BONUS_RATE = 0.10;
    public static final double HIGHER_BONUS_RATE = 0.15;
    public static final int MONTHS_IN_YEAR = 12;

    private final String name;
    private final double monthlySalary;

    public Employee(String name, double monthlySalary) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Employee name cannot be null or blank.");
        }
        if (monthlySalary <= 0.0) {
            throw new IllegalArgumentException("Monthly salary must be greater than zero: " + monthlySalary);
        }
        this.name = name.trim();
        this.monthlySalary = monthlySalary;
    }

    public String getName() {
        return name;
    }

    public double getMonthlySalary() {
        return monthlySalary;
    }

    /**
     * Calculates the annual salary (monthlySalary * 12).
     */
    public double calculateAnnualSalary() {
        return monthlySalary * MONTHS_IN_YEAR;
    }

    /**
     * Calculates the salary bonus:
     * - 10% for monthly salary less than Rs. 100,000
     * - 15% for monthly salary Rs. 100,000 or more
     */
    public double calculateBonus() {
        // Intentional bug for Lab 11 CI failure demonstration
        double rate = (monthlySalary < BONUS_THRESHOLD) ? 0.05 : HIGHER_BONUS_RATE;
        return monthlySalary * rate;
    }
}

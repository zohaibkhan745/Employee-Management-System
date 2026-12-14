package com.giki.ems;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * JUnit 5 unit tests for {@link Employee}.
 */
class EmployeeTest {

    private static final double DELTA = 0.001;

    @Test
    @DisplayName("Annual salary equals monthly salary multiplied by 12")
    void shouldCalculateAnnualSalary() {
        Employee employee = new Employee("Ali Raza", 75_000.0);
        assertEquals(900_000.0, employee.calculateAnnualSalary(), DELTA);
    }

    @Test
    @DisplayName("Bonus is 10% when monthly salary is below Rs. 100,000")
    void shouldCalculateTenPercentBonusBelowThreshold() {
        Employee employee = new Employee("Sara Khan", 80_000.0);
        assertEquals(8_000.0, employee.calculateBonus(), DELTA);
    }

    @Test
    @DisplayName("Bonus is 15% when monthly salary is exactly Rs. 100,000")
    void shouldCalculateFifteenPercentBonusAtThreshold() {
        Employee employee = new Employee("Bilal Ahmed", 100_000.0);
        assertEquals(15_000.0, employee.calculateBonus(), DELTA);
    }

    @Test
    @DisplayName("Bonus is 15% when monthly salary is above Rs. 100,000")
    void shouldCalculateFifteenPercentBonusAboveThreshold() {
        Employee employee = new Employee("Fatima Noor", 150_000.0);
        assertEquals(22_500.0, employee.calculateBonus(), DELTA);
    }

    @Test
    @DisplayName("Zero or negative monthly salary throws IllegalArgumentException")
    void shouldRejectInvalidSalaries() {
        assertThrows(IllegalArgumentException.class, () -> new Employee("Zero Salary", 0.0));
        assertThrows(IllegalArgumentException.class, () -> new Employee("Negative Salary", -25_000.0));
    }

    @Test
    @DisplayName("Null or blank employee name throws IllegalArgumentException")
    void shouldRejectInvalidNames() {
        assertThrows(IllegalArgumentException.class, () -> new Employee(null, 50_000.0));
        assertThrows(IllegalArgumentException.class, () -> new Employee("   ", 50_000.0));
    }
}

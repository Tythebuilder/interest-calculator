package com.demo;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit 5 Tests for InterestCalculator
 * Tests all interest calculation formulas
 */
public class InterestCalculatorTest {

    private InterestCalculator calc;

    @BeforeEach
    public void setUp() {
        calc = new InterestCalculator();
    }

    // ===== SIMPLE INTEREST TESTS =====

    @Test
    public void testSimpleInterest_BasicCase() {
        // SI = (10000 * 5 * 3) / 100 = 1500
        double result = calc.calculateSimpleInterest(10000, 5, 3);
        assertEquals(1500.0, result, 0.01, "Simple Interest should be 1500");
    }

    @Test
    public void testSimpleInterest_ZeroRate() {
        // If rate is 0, interest should be 0
        double result = calc.calculateSimpleInterest(5000, 0, 5);
        assertEquals(0.0, result, 0.01, "Interest with 0% rate should be zero");
    }

    @Test
    public void testSimpleInterest_ZeroTime() {
        // If time is 0, interest should be 0
        double result = calc.calculateSimpleInterest(5000, 5, 0);
        assertEquals(0.0, result, 0.01, "Interest with 0 years should be zero");
    }

    @Test
    public void testSimpleInterest_HighPrincipal() {
        // SI = (100000 * 10 * 2) / 100 = 20000
        double result = calc.calculateSimpleInterest(100000, 10, 2);
        assertEquals(20000.0, result, 0.01, "Simple interest for large principal");
    }

    @Test
    public void testSimpleInterest_NegativePrincipal_ThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            calc.calculateSimpleInterest(-1000, 5, 3);
        });
    }

    @Test
    public void testSimpleInterest_NegativeRate_ThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            calc.calculateSimpleInterest(1000, -5, 3);
        });
    }

    // ===== COMPOUND INTEREST TESTS =====

    @Test
    public void testCompoundInterest_BasicCase() {
        // CI = 10000 * (1.05)^3 - 10000 = 1576.25
        double result = calc.calculateCompoundInterest(10000, 5, 3);
        assertEquals(1576.25, result, 0.01, "Compound Interest should be approx 1576.25");
    }

    @Test
    public void testCompoundInterest_ZeroRate() {
        double result = calc.calculateCompoundInterest(5000, 0, 5);
        assertEquals(0.0, result, 0.01, "CI with 0% rate should be zero");
    }

    @Test
    public void testCompoundInterest_OneYear() {
        // For 1 year, CI should equal SI
        double si = calc.calculateSimpleInterest(10000, 8, 1);
        double ci = calc.calculateCompoundInterest(10000, 8, 1);
        assertEquals(si, ci, 0.01, "For 1 year, CI and SI should be equal");
    }

    @Test
    public void testCompoundInterest_GreaterThanSimple() {
        // For any t > 1 year, CI > SI
        double si = calc.calculateSimpleInterest(10000, 5, 3);
        double ci = calc.calculateCompoundInterest(10000, 5, 3);
        assertTrue(ci > si, "Compound interest should be greater than simple interest for t > 1");
    }

    @Test
    public void testCompoundInterest_NegativePrincipal_ThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            calc.calculateCompoundInterest(-500, 5, 2);
        });
    }

    // ===== TOTAL AMOUNT TESTS =====

    @Test
    public void testTotalAmountSimple() {
        // Total = 10000 + 1500 = 11500
        double result = calc.totalAmountSimple(10000, 5, 3);
        assertEquals(11500.0, result, 0.01, "Total with simple interest should be 11500");
    }

    @Test
    public void testTotalAmountCompound() {
        // Total = 10000 + 1576.25 = 11576.25
        double result = calc.totalAmountCompound(10000, 5, 3);
        assertEquals(11576.25, result, 0.01, "Total with compound interest should be 11576.25");
    }
}

package com.demo;

/**
 * Interest Calculator - Real-world Savings Account Calculator
 * Calculates Simple Interest and Compound Interest
 * Java 17 Compatible
 */
public class InterestCalculator {

    /**
     * Calculate Simple Interest
     * Formula: SI = (P * R * T) / 100
     */
    public double calculateSimpleInterest(double principal, double rate, double time) {
        if (principal < 0 || rate < 0 || time < 0) {
            throw new IllegalArgumentException("Values cannot be negative");
        }
        return (principal * rate * time) / 100;
    }

    /**
     * Calculate Compound Interest
     * Formula: CI = P * (1 + R/100)^T - P
     */
    public double calculateCompoundInterest(double principal, double rate, double time) {
        if (principal < 0 || rate < 0 || time < 0) {
            throw new IllegalArgumentException("Values cannot be negative");
        }
        double amount = principal * Math.pow((1 + rate / 100), time);
        return amount - principal;
    }

    /**
     * Total amount after Simple Interest
     */
    public double totalAmountSimple(double principal, double rate, double time) {
        return principal + calculateSimpleInterest(principal, rate, time);
    }

    /**
     * Total amount after Compound Interest
     */
    public double totalAmountCompound(double principal, double rate, double time) {
        return principal + calculateCompoundInterest(principal, rate, time);
    }

    public static void main(String[] args) {
        InterestCalculator calc = new InterestCalculator();

        double principal = 10000;
        double rate      = 5.0;
        double time      = 3;

        System.out.println("===== Interest Calculator - Savings Account =====");
        System.out.printf("Principal Amount : Rs. %.2f%n", principal);
        System.out.printf("Rate of Interest : %.1f%%%n", rate);
        System.out.printf("Time Period      : %.0f years%n", time);
        System.out.println("-------------------------------------------------");

        double si = calc.calculateSimpleInterest(principal, rate, time);
        System.out.printf("Simple Interest  : Rs. %.2f%n", si);
        System.out.printf("Total (SI)       : Rs. %.2f%n", calc.totalAmountSimple(principal, rate, time));

        double ci = calc.calculateCompoundInterest(principal, rate, time);
        System.out.printf("Compound Interest: Rs. %.2f%n", ci);
        System.out.printf("Total (CI)       : Rs. %.2f%n", calc.totalAmountCompound(principal, rate, time));
        System.out.println("=================================================");
    }
}

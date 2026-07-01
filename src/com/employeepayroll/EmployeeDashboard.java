package com.employeepayroll;

import java.util.Comparator;
import java.util.List;

public class EmployeeDashboard implements Dashboard {

    private List<PaySlip> paySlips;

    public EmployeeDashboard(List<PaySlip> paySlips) {
        this.paySlips = paySlips;
    }

    @Override
    public void displayDashboard() {

        System.out.println("\n========================================");
        System.out.println("       EMPLOYEE PAYROLL DASHBOARD");
        System.out.println("========================================");

        System.out.println("\nRecent Payslips (Top 3)");

        paySlips.stream()
                .sorted(Comparator.comparingDouble(PaySlip::getNetSalary).reversed())
                .limit(3)
                .forEach(System.out::println);

        double total = paySlips.stream()
                .mapToDouble(PaySlip::getNetSalary)
                .sum();

        System.out.println("\n----------------------------------------");
        System.out.println("YTD Earnings : " + total);
        System.out.println("----------------------------------------");
    }
}

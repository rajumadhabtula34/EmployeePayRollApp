package com.employeepayroll;

public class SalaryComponents {

    private double basicSalary;
    private double hra;
    private double da;
    private double pf;
    private double tax;

    public SalaryComponents(double basicSalary) {

        this.basicSalary = basicSalary;
        this.hra = basicSalary * 0.20;
        this.da = basicSalary * 0.10;
        this.pf = basicSalary * 0.12;
        this.tax = basicSalary * 0.05;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public double getHra() {
        return hra;
    }

    public double getDa() {
        return da;
    }

    public double getPf() {
        return pf;
    }

    public double getTax() {
        return tax;
    }

    public double getGrossSalary() {
        return basicSalary + hra + da;
    }

    public double getNetSalary() {
        return getGrossSalary() - pf - tax;
    }
}

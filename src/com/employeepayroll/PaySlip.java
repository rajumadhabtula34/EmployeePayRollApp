package com.employeepayroll;

import java.util.Objects;

public class PaySlip implements Cloneable {

    private final Employee employee;
    private final double hra;
    private final double da;
    private final double deductions;
    private final double netSalary;

    public PaySlip(Employee employee) {

        this.employee = employee;

        this.hra = employee.getSalary() * 0.20;
        this.da = employee.getSalary() * 0.10;
        this.deductions = employee.getSalary() * 0.05;
        this.netSalary = employee.getSalary() + hra + da - deductions;
    }

    public Employee getEmployee() {
        return employee;
    }

    public double getNetSalary() {
        return netSalary;
    }

    @Override
    public PaySlip clone() {
        return new PaySlip(employee);
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj)
            return true;

        if (obj == null || getClass() != obj.getClass())
            return false;

        PaySlip other = (PaySlip) obj;

        return Objects.equals(employee.getEmployeeId(),
                              other.employee.getEmployeeId());
    }

    @Override
    public int hashCode() {
        return Objects.hash(employee.getEmployeeId());
    }

    @Override
    public String toString() {

        return "\n========== PAYSLIP ==========" +
                "\nEmployee ID : " + employee.getEmployeeId() +
                "\nName        : " + employee.getName() +
                "\nBasic Salary: " + employee.getSalary() +
                "\nHRA (20%)   : " + hra +
                "\nDA (10%)    : " + da +
                "\nDeductions  : " + deductions +
                "\n-----------------------------" +
                "\nNet Salary  : " + netSalary +
                "\n=============================";
    }
}
package com.employeepayroll;

public class PaySlip {

    // Aggregation
    private Employee employee;

    // Composition
    private SalaryComponents salary;

    public PaySlip(Employee employee) {

        this.employee = employee;

        // Payslip creates SalaryComponents
        this.salary = new SalaryComponents(employee.getSalary());
    }

    @Override
    public String toString() {

        return "\n=========== MONTHLY PAYSLIP ==========="
                + "\nEmployee ID   : " + employee.getEmployeeId()
                + "\nEmployee Name : " + employee.getName()
                + "\n---------------------------------------"
                + "\nBasic Salary  : " + salary.getBasicSalary()
                + "\nHRA           : " + salary.getHra()
                + "\nDA            : " + salary.getDa()
                + "\nGross Salary  : " + salary.getGrossSalary()
                + "\nPF            : " + salary.getPf()
                + "\nTax           : " + salary.getTax()
                + "\n---------------------------------------"
                + "\nNet Salary    : " + salary.getNetSalary();
    }
}
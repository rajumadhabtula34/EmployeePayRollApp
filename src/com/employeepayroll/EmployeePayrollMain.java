package com.employeepayroll;

public class EmployeePayrollMain {

    public static void main(String[] args) {

        // Create Employee
        Employee employee = new Employee(
                "EMP1001",
                "Ram Raj",
                "ram@gmail.com",
                "9876543210",
                50000
        );

        // Generate Payslip
        PayrollService payrollService = new PayrollService();
        PaySlip paySlip = payrollService.generatePayslip(employee);

        // Display Payslip
        System.out.println(paySlip);

        // Download Payslip
        FileService fileService = new FileService();
        fileService.downloadPayslip(paySlip);

    }
}
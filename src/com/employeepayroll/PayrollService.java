package com.employeepayroll;

public class PayrollService {

    public PaySlip generatePayslip(Employee employee) {

        return new PaySlip(employee);

    }

}

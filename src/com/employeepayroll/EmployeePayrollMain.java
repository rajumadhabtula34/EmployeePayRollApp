package com.employeepayroll;

import java.util.ArrayList;
import java.util.List;

public class EmployeePayrollMain {

    public static void main(String[] args) {

        Employee employee =
                new Employee(
                        "EMP1001",
                        "Ram Raj",
                        "ram@gmail.com",
                        "9876543210",
                        50000);

        PayrollService payrollService =
                new PayrollService();

        List<PaySlip> paySlips =
                new ArrayList<>();

        for (int i = 0; i < 5; i++) {

            PaySlip paySlip =
                    payrollService.generatePayslip(employee);

            paySlips.add(paySlip);

        }

        DashboardService dashboardService =
                new DashboardService();

        dashboardService.loadDashboard(paySlips);

    }
}
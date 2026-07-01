package com.employeepayroll;

import java.util.List;

public class DashboardFactory {

    public static Dashboard getDashboard(List<PaySlip> paySlips) {

        return new EmployeeDashboard(paySlips);

    }

}
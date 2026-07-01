package com.employeepayroll;

import java.util.List;

public class DashboardService {

    public void loadDashboard(List<PaySlip> paySlips) {

        Dashboard dashboard =
                DashboardFactory.getDashboard(paySlips);

        System.out.println("\nDashboard Type : "
                + dashboard.getClass().getSimpleName());

        dashboard.displayDashboard();

    }

}
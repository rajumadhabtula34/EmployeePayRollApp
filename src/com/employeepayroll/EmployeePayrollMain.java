package com.employeepayroll;

public class EmployeePayrollMain {

    public static void main(String[] args) {

        Employee employee =
                new Employee(
                        "EMP1001",
                        "Ram Raj",
                        "ram@gmail.com",
                        "9876543210",
                        50000);

        ValidationService validator =
                new ValidationService();

        try {

            validator.validateEmployee(employee,
                    "Ram@1234");

            System.out.println("Validation Successful");

        }

        catch (Exception e) {

            System.out.println(e.getMessage());

        }

    }

}
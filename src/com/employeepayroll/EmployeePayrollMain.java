package com.employeepayroll;

import java.util.Scanner;

public class EmployeePayrollMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("========== Employee Registration ==========\n");

        String employeeId;

        while (true) {
            System.out.print("Enter Employee ID (EMP1001): ");
            employeeId = sc.nextLine();

            if (ValidationUtil.validEmployeeId(employeeId))
                break;

            System.out.println("Invalid Employee ID!\n");
        }

        System.out.print("Enter Name : ");
        String name = sc.nextLine();

        String email;

        while (true) {

            System.out.print("Enter Email : ");
            email = sc.nextLine();

            if (ValidationUtil.validEmail(email))
                break;

            System.out.println("Invalid Email!\n");
        }

        String phone;

        while (true) {

            System.out.print("Enter Phone : ");
            phone = sc.nextLine();

            if (ValidationUtil.validPhoneNumber(phone))
                break;

            System.out.println("Invalid Phone Number!\n");
        }

        System.out.print("Enter Salary : ");
        double salary = sc.nextDouble();
        sc.nextLine();

        System.out.print("Enter Username : ");
        String username = sc.nextLine();

        System.out.print("Enter Password : ");
        String password = sc.nextLine();

        UserAccount account = new UserAccount("Raju", "Raju@2004");

        Employee employee = new Employee(
                employeeId,
                name,
                email,
                phone,
                salary,
                account);

        System.out.println("\nRegistration Successful!");

        System.out.println(employee);
    }
}
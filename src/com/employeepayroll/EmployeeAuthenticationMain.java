package com.employeepayroll;

import java.util.Scanner;

public class EmployeeAuthenticationMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        User user = new RegularEmployee("ram123", "hello123");

        int attempts = 3;

        while (attempts > 0) {

            System.out.println("\n===== Employee Login =====");

            System.out.print("Username : ");
            String username = sc.nextLine();

            System.out.print("Password : ");
            String password = sc.nextLine();

            if (user.authenticate(username, password)) {

                System.out.println("\nLogin Successful!");
              
                return;
            }

            attempts--;

            if (attempts > 0) {
                System.out.println("\nInvalid Username or Password.");
                System.out.println("Attempts Left : " + attempts);
            } else {
                System.out.println("\nAccount Locked.");
                System.out.println("Maximum Login Attempts Reached.");
            }
        }

        sc.close();
    }
}

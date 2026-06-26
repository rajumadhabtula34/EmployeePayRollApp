# UC1 - Employee Registration

## Description
Implemented the Employee Registration feature for the Employee Payroll Application using Object-Oriented Programming (OOP) concepts. This use case allows users to register an employee after validating the input details.

## Objective
- Register a new employee.
- Validate employee details using Regular Expressions.
- Create Employee and UserAccount objects.
- Display employee registration details.

## Features
- Employee ID validation (`EMP` followed by 4 digits)
- Email validation
- Phone number validation
- Password encoding using Base64
- Employee registration confirmation

## OOP Concepts Used
- Encapsulation
- Constructor Overloading
- Composition
- Method Overriding (`toString()`)
- Regular Expressions (Regex)

## Classes
- Employee
- UserAccount
- ValidationUtil
- EmployeePayrollMain

## Validation Rules
- Employee ID: `EMP1001`
- Email: Valid email format (e.g., `john@gmail.com`)
- Phone Number: Starts with 6-9 and contains exactly 10 digits

## Sample Output

```
========== Employee Registration ==========

Enter Employee ID : EMP1001
Enter Name : Ram Raj
Enter Email : ram@gmail.com
Enter Phone : 9876543210
Enter Salary : 50000
Enter Username : ram123
Enter Password : ********

Registration Successful!
```

## Author
**Ram Raj**
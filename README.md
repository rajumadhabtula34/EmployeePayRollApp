# UC3 - Payslip Generation

## Description
Implemented the Payslip Generation feature for the Employee Payroll Application. This use case calculates salary components, applies statutory deductions, and generates a formatted monthly payslip for an employee.

## Objective
- Generate a monthly employee payslip.
- Calculate salary components.
- Apply deductions such as PF and Tax.
- Display the gross and net salary in a formatted payslip.

## Features
- Basic Salary Calculation
- HRA Calculation (20%)
- DA Calculation (10%)
- PF Deduction (12%)
- Tax Deduction (5%)
- Gross Salary Calculation
- Net Salary Calculation
- Formatted Payslip Generation

## OOP Concepts Used
- Composition
- Aggregation
- Encapsulation
- Method Overriding (`toString()`)

## Classes
- Employee
- SalaryComponents
- Payslip
- PayrollService
- EmployeePayrollMain

## Relationships
- **Aggregation:** Payslip has an Employee.
- **Composition:** Payslip creates and owns SalaryComponents.

## Sample Output

```
=========== MONTHLY PAYSLIP ===========

Employee ID   : EMP1001
Employee Name : Ram Raj

---------------------------------------

Basic Salary  : 50000.0
HRA           : 10000.0
DA            : 5000.0
Gross Salary  : 65000.0

PF            : 6000.0
Tax           : 2500.0

---------------------------------------

Net Salary    : 56500.0
```

## Author
**Ram Raj**
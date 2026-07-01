# Use Case 6 – Input Validation

## Objective

Implement a centralized validation system to verify employee input before processing payroll operations. The validation service ensures that employee details follow predefined formats using regular expressions and custom exceptions, preventing invalid data from entering the system.

---

## Features

* Validate employee ID format
* Validate email address using RegEx
* Validate phone number format
* Validate password strength
* Fail-fast validation approach
* User-friendly error messages
* Centralized validation service

---

## Technologies Used

* Java
* Exception Handling
* Custom Exceptions
* Regular Expressions (RegEx)
* Object-Oriented Programming

---

## Concepts Covered

* Exception Inheritance
* Custom Exception Classes
* RegEx Pattern Matching
* Input Sanitization
* Fail-Fast Validation
* Centralized Validation Logic

---

## Validation Rules

* Employee ID: `EMP` followed by 4 digits (Example: `EMP1001`)
* Email: Standard email format
* Phone Number: 10 digits starting with 6–9
* Password:

  * Minimum 8 characters
  * At least one uppercase letter
  * At least one lowercase letter
  * At least one digit
  * At least one special character

---

## Project Flow

User Input

↓

Validation Service

↓

RegEx Verification

↓

Valid → Continue Processing

OR

Invalid → Throw Custom Exception

↓

Display User-Friendly Error Message

---

## Benefits

* Prevents invalid data entry
* Improves application reliability
* Reusable validation methods
* Consistent error handling
* Easy to extend with new validation rules

---

## Sample Output

```text
Validation Successful
```

Or, for invalid input:

```text
Invalid Email Format
```

---

## Future Enhancements

* Aadhaar validation
* PAN validation
* Date of joining validation
* Salary range validation
* International phone number support
* Client-side validation for web applications

---

## Conclusion

This use case demonstrates robust input validation using Java custom exceptions and regular expressions. It centralizes validation logic, enforces consistent input rules, and improves application security and reliability through fail-fast validation.

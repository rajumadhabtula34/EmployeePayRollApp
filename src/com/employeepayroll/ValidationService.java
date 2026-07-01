package com.employeepayroll;

public class ValidationService {

    public void validateEmployee(Employee employee, String password)
            throws InvalidEmailException,
            InvalidPhoneException,
            InvalidPasswordException,
            InvalidEmployeeIdException {

        validateEmployeeId(employee.getEmployeeId());
        validateEmail(employee.getEmail());
        validatePhone(employee.getPhone());
        validatePassword(password);

    }

    private void validateEmployeeId(String id)
            throws InvalidEmployeeIdException {

        if (!id.matches("EMP\\d{4}")) {
            throw new InvalidEmployeeIdException(
                    "Employee ID must be in format EMP1001");
        }
    }

    private void validateEmail(String email)
            throws InvalidEmailException {

        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {

            throw new InvalidEmailException(
                    "Invalid Email Format");

        }
    }

    private void validatePhone(String phone)
            throws InvalidPhoneException {

        if (!phone.matches("[6-9][0-9]{9}")) {

            throw new InvalidPhoneException(
                    "Phone number must contain 10 digits");

        }
    }

    private void validatePassword(String password)
            throws InvalidPasswordException {

        String regex =
                "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,}$";

        if (!password.matches(regex)) {

            throw new InvalidPasswordException(
                    "Password must contain uppercase, lowercase, number, special character and minimum 8 characters");

        }
    }
}
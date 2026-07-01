package com.employeepayroll;

public class Employee {

    private String employeeId;
    private String name;
    private String email;
    private String phone;
    private double salary;
    private UserAccount account;

    public Employee() {

    }

    public Employee(String employeeId, String name, String email,
                    String phone, double salary, UserAccount account) {

        this.employeeId = employeeId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.salary = salary;
        this.account = account;
    }
    public Employee(String employeeId,String name,String email,String phone,double salary) {

        this.employeeId = employeeId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "\nEmployee Details\n" +
                "-------------------------\n" +
                "Employee ID : " + employeeId +
                "\nName        : " + name +
                "\nEmail       : " + email +
                "\nPhone       : " + phone +
                "\nSalary      : " + salary +
                "\n" + account;
    }

	public String getEmployeeId() {
		// TODO Auto-generated method stub
		return employeeId;
	}

	public String getName() {
		// TODO Auto-generated method stub
		return name;
	}

	public double getSalary() {
		// TODO Auto-generated method stub
		return salary;
	}

	public String getEmail() {
		// TODO Auto-generated method stub
		return email;
	}

	public String getPhone() {
		// TODO Auto-generated method stub
		return phone;
	}
}

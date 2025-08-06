package com.cg.eis.exception;

import com.cg.eis.exception.EmployeeException;

public class EmployeeSalaryValidator {
    public static void main(String[] args) {
        int salary = 2500;

        try {
            if (salary < 3000) {
                throw new EmployeeException("Salary must be >= 3000");
            } else {
                System.out.println("Valid salary: " + salary);
            }
        } catch (EmployeeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

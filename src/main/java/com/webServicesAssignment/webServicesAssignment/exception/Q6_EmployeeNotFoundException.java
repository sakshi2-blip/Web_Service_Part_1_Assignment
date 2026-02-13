package com.webServicesAssignment.webServicesAssignment.exception;

public class Q6_EmployeeNotFoundException extends RuntimeException {
    public Q6_EmployeeNotFoundException(int id){
        super("Employee not found with this id: " + id);
    }
}

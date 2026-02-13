package com.webServicesAssignment.webServicesAssignment.service;


import com.webServicesAssignment.webServicesAssignment.exception.Q6_EmployeeNotFoundException;
import com.webServicesAssignment.webServicesAssignment.model.Emp_Model;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class Q6_Exception_service {
    private Map<Integer , Emp_Model>emp= new HashMap<>();
    public Q6_Exception_service(){
        emp.put(101,new Emp_Model(101, "Cream" , 75000));
        emp.put(102, new Emp_Model(102, "Powder" , 65000));
    }
    public Emp_Model getById(int id){
        Emp_Model p = emp.get(id);

        if(p==null){
            throw new Q6_EmployeeNotFoundException(id);
        }
        return p;
    }
}

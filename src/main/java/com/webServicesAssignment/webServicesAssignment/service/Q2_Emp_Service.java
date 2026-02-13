package com.webServicesAssignment.webServicesAssignment.service;

import com.webServicesAssignment.webServicesAssignment.model.Emp_Model;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class Q2_Emp_Service {
    private Map<Integer , Emp_Model> employeeMap = new HashMap<>();
    //Add employee
    public Emp_Model addEmp(Emp_Model emp){
        employeeMap.put(emp.getId() , emp);
        return emp;

    }

    //getById
    public Emp_Model getEmp(int id){
        return employeeMap.get(id);
    }
    public List<Emp_Model> getAllEmp(){
        return new ArrayList<>(employeeMap.values());
    }
    public Emp_Model updateEmp(int id , Emp_Model emp){
        employeeMap.put(id , emp);
        return emp;
    }


    public String deleteEMp(int id){
        employeeMap.remove(id);
        return "User Removed Successfully";
    }



}

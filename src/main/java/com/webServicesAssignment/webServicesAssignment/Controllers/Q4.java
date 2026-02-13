package com.webServicesAssignment.webServicesAssignment.Controllers;

import com.webServicesAssignment.webServicesAssignment.model.Emp_Model;
import com.webServicesAssignment.webServicesAssignment.service.Q2_Emp_Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/Q4")
public class Q4 {

    @Autowired
    private Q2_Emp_Service service;
    public Q4(Q2_Emp_Service service){
        this.service = service;
    }

    @GetMapping("/{id}")
    public Emp_Model getById(@PathVariable int id){
        return service.getEmp(id);
    }

}

package com.webServicesAssignment.webServicesAssignment.Controllers;

import com.webServicesAssignment.webServicesAssignment.model.Emp_Model;
import com.webServicesAssignment.webServicesAssignment.service.Q2_Emp_Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@RestController
@RequestMapping("/Q3")
public class Q3 {

    @Autowired
    private Q2_Emp_Service service;

    public Q3(Q2_Emp_Service service){
        this.service = service;
    }

    @GetMapping
    public List<Emp_Model> getAll(){
        return service.getAllEmp();
    }

}


package com.webServicesAssignment.webServicesAssignment.Controllers;

import com.webServicesAssignment.webServicesAssignment.model.Emp_Model;
import com.webServicesAssignment.webServicesAssignment.service.Q6_Exception_service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/employees")
public class Q6 {

    private final Q6_Exception_service service;
    public Q6(Q6_Exception_service service){
        this.service = service;
    }

    @GetMapping("/{id}")
    public Emp_Model get(@PathVariable int id){
        return service.getById(id);
    }
}

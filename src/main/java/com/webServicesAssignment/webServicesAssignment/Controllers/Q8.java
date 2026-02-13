package com.webServicesAssignment.webServicesAssignment.Controllers;

import com.webServicesAssignment.webServicesAssignment.model.Emp_Model;
import com.webServicesAssignment.webServicesAssignment.service.Q2_Emp_Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Q8")
public class Q8 {

    @Autowired
    private Q2_Emp_Service service;

    public Q8(Q2_Emp_Service service){
        this.service = service;
    }

    //Question 8
    @PutMapping("/{id}")
    public Emp_Model update(@PathVariable int id , @RequestBody Emp_Model emp){
        return service.updateEmp(id,emp);
    }

}

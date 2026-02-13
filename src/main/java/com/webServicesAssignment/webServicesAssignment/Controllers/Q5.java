package com.webServicesAssignment.webServicesAssignment.Controllers;

import com.webServicesAssignment.webServicesAssignment.model.Emp_Model;
import com.webServicesAssignment.webServicesAssignment.service.Q2_Emp_Service;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/Q5")
public class Q5 {

   private Q2_Emp_Service service;

   public Q5(Q2_Emp_Service service){
       this.service = service;
   }
    @PostMapping
    public Emp_Model add(@Valid @RequestBody Emp_Model emp){
        return service.addEmp(emp);
    }
}

package com.webServicesAssignment.webServicesAssignment.Controllers;

import com.webServicesAssignment.webServicesAssignment.service.Q2_Emp_Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/Q7")
public class Q7 {

    @Autowired
    private Q2_Emp_Service service;

    public Q7(Q2_Emp_Service service){
        this.service = service;
    }


    //for Question 7
    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id){
        return service.deleteEMp(id);
    }

}

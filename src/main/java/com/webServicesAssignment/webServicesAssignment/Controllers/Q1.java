package com.webServicesAssignment.webServicesAssignment.Controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Q1 {

    @GetMapping("/Q1")
    public String welcome(){
        return "Welcome to spring boot";
    }
}

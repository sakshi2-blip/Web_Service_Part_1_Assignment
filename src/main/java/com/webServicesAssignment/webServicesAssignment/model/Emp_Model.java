package com.webServicesAssignment.webServicesAssignment.model;

import jakarta.validation.constraints.*;
import org.jspecify.annotations.NonNull;

public class Emp_Model {


    @NotNull(message = "id is required")
    private int id;

    @NotBlank(message = "Name is required")
    @Size(max = 50 , min = 3 , message = "3-20 characters")
    private String name;

    @NotNull(message = "age is required")
    @Min(value = 15 , message = "atleast 15")
    @Max(value = 50 , message = "atmost 50")
    private int age;

    public Emp_Model(){}

    public Emp_Model(int id , String name , int age){
        this.name = name;
        this.id = id;
        this.age = age;
    }


    public int getId(){
        return id;
    }
    public void setId(int id){
        this.id = id;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }
    public int getAge(){
        return age;
    }
    public void setAge(int age){
        this.age = age;
    }

}

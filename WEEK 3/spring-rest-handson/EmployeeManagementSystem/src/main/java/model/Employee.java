package com.employee.employeemanagementsystem.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

public class Employee {

    private int id;

    @NotBlank(message = "Name cannot be empty")
    @Size(min = 3, max = 20, message = "Name should contain 3 to 20 characters")
    private String name;

    @NotNull(message = "Age cannot be null")
    @Min(value = 18, message = "Minimum age is 18")
    @Max(value = 60, message = "Maximum age is 60")
    private Integer age;

    @NotBlank(message = "Department cannot be empty")
    private String department;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate joiningDate;

    public Employee() {
    }

    public Employee(int id, String name, Integer age, String department, LocalDate joiningDate) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.department = department;
        this.joiningDate = joiningDate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public LocalDate getJoiningDate() {
        return joiningDate;
    }

    public void setJoiningDate(LocalDate joiningDate) {
        this.joiningDate = joiningDate;
    }
}
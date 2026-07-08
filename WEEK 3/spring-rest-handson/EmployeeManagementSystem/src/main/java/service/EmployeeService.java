package com.employee.employeemanagementsystem.service;

import com.employee.employeemanagementsystem.model.Employee;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeService {

    List<Employee> employees = new ArrayList<>();

    // GET
    public List<Employee> getAllEmployees() {
        return employees;
    }

    // POST
    public Employee addEmployee(Employee employee) {
        employees.add(employee);
        return employee;
    }

    // PUT
    public Employee updateEmployee(int id, Employee employee) {

        for (Employee e : employees) {

            if (e.getId() == id) {

                e.setName(employee.getName());
                e.setAge(employee.getAge());
                e.setDepartment(employee.getDepartment());
                e.setJoiningDate(employee.getJoiningDate());

                return e;
            }
        }

        return null;
    }

    // DELETE
    public String deleteEmployee(int id) {

        employees.removeIf(e -> e.getId() == id);

        return "Employee Deleted Successfully";
    }
}
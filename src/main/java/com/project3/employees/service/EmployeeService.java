package com.project3.employees.service;

import com.project3.employees.entity.Employee;
import com.project3.employees.request.EmployeeRequest;

import java.util.List;

public interface EmployeeService {

    List<Employee> findAll();
    Employee findById(long Id);
    Employee save(EmployeeRequest employeeRequest);
    Employee update(long Id, EmployeeRequest employeeRequest);
    void deleteById(long Id);
}

package com.project3.employees.service;

import com.project3.employees.dao.EmployeeDAO;
import com.project3.employees.entity.Employee;
import com.project3.employees.request.EmployeeRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeDAO employeeDAO;


    @Autowired
    public EmployeeServiceImpl(EmployeeDAO theEmployeeDao) {
        employeeDAO = theEmployeeDao;
    }
   public Employee convertToEmployee(int id, EmployeeRequest employeeRequest){
        return new Employee(id, employeeRequest.getFirstname(),
                employeeRequest.getLastname(),
                employeeRequest.getEmail());

   }
    @Override
    public List<Employee> findAll() {
        return employeeDAO.findAll();
    }

    @Override
    public Employee findById(int Id) {
        return employeeDAO.findById(Id);
    }

    @Override
    public Employee update(int Id, EmployeeRequest employeeRequest) {
        Employee data = convertToEmployee(Id,employeeRequest);
        return employeeDAO.save(data);
    }

    @Override
    public Employee save(EmployeeRequest employeeRequest) {
        Employee data = convertToEmployee(0,employeeRequest);
        return employeeDAO.save(data);
    }

    @Override
    public void delete(int Id) {
         employeeDAO.delete(Id);
    }
}

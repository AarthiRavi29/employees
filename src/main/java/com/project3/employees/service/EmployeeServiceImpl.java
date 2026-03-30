package com.project3.employees.service;

//import com.project3.employees.dao.EmployeeDAO;
import com.project3.employees.dao.EmployeeRepository;
import com.project3.employees.entity.Employee;
import com.project3.employees.request.EmployeeRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;


@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;


    @Autowired
    public EmployeeServiceImpl(EmployeeRepository theEmployeeRepository) {

        employeeRepository = theEmployeeRepository;
    }
   public Employee convertToEmployee(long id, EmployeeRequest employeeRequest){
        return new Employee(id, employeeRequest.getFirstname(),
                employeeRequest.getLastname(),
                employeeRequest.getEmail());

   }
    @Override
    public List<Employee> findAll() {

        return employeeRepository.findAll();
    }

    @Override
    public Employee findById(long Id) {

        Optional<Employee> result = employeeRepository.findById(Id);
        Employee theEmployee = null;

        if(result.isPresent()){
            return theEmployee = result.get();
        }
        else{
            throw  new RuntimeException("Did not find the ID -" + Id);
        }

    }
@Transactional
    @Override
    public Employee update(long Id, EmployeeRequest employeeRequest) {
        Employee data = convertToEmployee(Id,employeeRequest);
        return employeeRepository.save(data);
    }
@Transactional
    @Override
    public Employee save(EmployeeRequest employeeRequest) {
        Employee data = convertToEmployee(0,employeeRequest);
        return employeeRepository.save(data);
    }
    @Transactional
    @Override
    public void deleteById(long Id) {
        employeeRepository.deleteById(Id);
    }
}

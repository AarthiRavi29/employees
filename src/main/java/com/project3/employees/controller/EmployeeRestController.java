package com.project3.employees.controller;

import com.project3.employees.entity.Employee;
import com.project3.employees.request.EmployeeRequest;
import com.project3.employees.service.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@Tag(name = "Emploee Rest API", description = "operation related to employees service")
@RequestMapping("/api/employees")
public class EmployeeRestController {

    private final EmployeeService employeeService;

    public EmployeeRestController(EmployeeService theEmployeeService){

        employeeService = theEmployeeService;
    }
    /*@Operation(summary = "Get all the Employee", description = "Retrive the list of all the employee")
    @GetMapping
    public List<Employee> findAll(){

        return  employeeService.findAll();
    }*/
    @Operation(summary = "get the employee for respective ID", description = "retrive the respective employee")
    @GetMapping("/{Id}")
    public ResponseEntity<Employee> findById(@PathVariable @Min(value = 1) int Id) {
        return new  ResponseEntity<>(employeeService.findById(Id),HttpStatus.OK);
    }
    @Operation(summary = "Create a new Employee", description = "create a new employee with given detail")
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/create")
    public Employee save(@Valid @RequestBody EmployeeRequest employeeRequest) {
        return employeeService.save(employeeRequest);
    }
    @Operation(summary = "Update the Employee", description = "update the given details for current employee")
    @ResponseStatus(HttpStatus.OK)
    @PutMapping("/update/{Id}")
    public Employee update(@PathVariable @Min(value = 1) int Id,@Valid @RequestBody EmployeeRequest employeeRequest){
        return  employeeService.update(Id, employeeRequest);
    }
    @Operation(summary = "Delete the Employee",description = "Delete the employee for given ID")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/remove/{Id}")
    public void delete(@PathVariable @Min(value = 1) int Id) {
      employeeService.delete(Id);
    }
}

package com.project3.employees.dao;

import com.project3.employees.entity.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Repository
public class EmployeeeDaoJpaImpl implements EmployeeDAO{

  /* private final EntityManager entityManager;
  @Autowired
    public EmployeeeDaoJpaImpl(EntityManager theEntityManager){
        entityManager = theEntityManager;
    }
    @Override
    public List<Employee> findAll() {
      //create a query
        TypedQuery<Employee> querry = entityManager.createQuery("From Employee", Employee.class);
        //execute the query and get the result
        List<Employee> employees = querry.getResultList();
        //return result
        return employees;
    }
    @Transactional
    @Override
    public Employee findById(int Id) {
      Employee findEmployee = entityManager.find(Employee.class, Id);
        return findEmployee;
    }
    @Transactional
    @Override
    public Employee save(Employee employee) {
      Employee saveEmp = entityManager.merge(employee);
      return saveEmp;

    }
    @Transactional
    @Override
    public void delete(int Id) {
    Employee dropEmp = entityManager.find(Employee.class,Id);
    entityManager.remove(dropEmp);
    }*/
}

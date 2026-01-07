package com.RESTAPI.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.RESTAPI.entity.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

	
	//it for getbyname
	List<Employee>findByName(String name);
	
	//find by salary
	
    List<Employee> findBySalaryGreaterThan(double salary);
    
    //find by name starting with
    
//    List<Employee> findByNameStartingwith(String name);
    
    //find by name ending with
    

	
}

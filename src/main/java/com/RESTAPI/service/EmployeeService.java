package com.RESTAPI.service;

import java.util.List;
import java.util.Map;

import com.RESTAPI.entity.Employee;
import com.RESTAPI.entity.EmployeePassword;

public interface EmployeeService {

//	public abstract String saveEmployee(Employee employee);// by default it done public abstract it write complier
	
	    String saveEmployee(Employee employee);

        Employee getById(Integer id);
        
        
        //get all employee
        
        List<Employee> getAllEmployees();
        
        //to update the employee
        
        String updateEmployee(Integer id, Employee employee);
        
        //update only perticular field
        
       String updatePassword(int id, EmployeePassword password);

       //delete data
       
       String deleteEmployee(int id,EmployeePassword password);
       
       
     //Angular- String response not used for delete
   	//Angular-key- value
       
       Map<String,String> deleteEmployee(int id);
       
       //find by name
       
     List<Employee> getByName(String name);
     
     //find by salary
     
	List<Employee> findBySalaryGreater(double salary);

}


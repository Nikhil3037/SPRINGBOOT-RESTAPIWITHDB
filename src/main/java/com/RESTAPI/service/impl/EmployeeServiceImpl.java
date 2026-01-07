package com.RESTAPI.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.RESTAPI.entity.Employee;
import com.RESTAPI.entity.EmployeePassword;
import com.RESTAPI.exception.EmployeeNotFoundException;
import com.RESTAPI.repository.EmployeeRepository;
import com.RESTAPI.service.EmployeeService;
@Service
public class EmployeeServiceImpl implements EmployeeService {

	@Autowired
	EmployeeRepository employeeRepository;
	
	@Override
	public String saveEmployee(Employee employee) {
		
		employeeRepository.save(employee);
		
		return "Employee Register Successfully";
	}
	
	@Override
	public Employee getById(Integer id) {
		
		Optional<Employee> byId = employeeRepository.findById(id);
		
		if(byId.isPresent())
		{
			Employee employee=byId.get();

			return employee; 
		}
		throw new EmployeeNotFoundException("Employee not found with id:"+id);
	}

	@Override
	public List<Employee> getAllEmployees() {

		return employeeRepository.findAll();
	}

	//update employee
	@Override
	public String updateEmployee(Integer id, Employee employee) {

		Optional<Employee> byId = employeeRepository.findById(id);
		
         if(byId.isPresent())
         {
        	 Employee dbemp=byId.get();
        	 dbemp.setAddress(employee.getAddress());
        	 dbemp.setDep(employee.getDep());
        	 dbemp.setEmail(employee.getEmail());
        	 dbemp.setName(employee.getName());
        	 dbemp.setPassword(employee.getPassword());
        	 dbemp.setSalary(employee.getSalary());

        	 employeeRepository.save(dbemp);
        	 
        	 return "Employee Updated Success";
        	 
         }
         
 		throw new EmployeeNotFoundException("Employee not found with id:"+id);
	}

	
	//update only perticular field
	@Override
	public String updatePassword(int id, EmployeePassword password) {

		Optional<Employee> byId = employeeRepository.findById(id);
		
		if(byId.isPresent())
		{
			Employee employee=byId.get();
			employee.setPassword(password.getPassword());
			
			employeeRepository.save(employee);
		
		return "Password Updated";
		}
		throw new EmployeeNotFoundException("Employee not found with id:"+id);
	}

	//delete emp
//	@Override
//	public String deleteEmployee(int id) {
//
//		boolean existsById = employeeRepository.existsById(id);
//		
//		if(existsById== true) {
//			
//			employeeRepository.deleteById(id);
//	
//		
//		return "Deleted";
//	}
//	
//	throw new EmployeeNotFoundException("Employee not found with id:"+id);
//
//}
	

	
	
	public Map<String,String> deleteEmployee(int id) {

		boolean existsById = employeeRepository.existsById(id);
		
		if(existsById== true) {
			
			employeeRepository.deleteById(id);
	
		Map<String,String> map=new HashMap<String, String>();
		map.put("Message", "Deleted Success");
		return map;
	}
	
	throw new EmployeeNotFoundException("Employee not found with id:"+id);

}

	@Override
	public String deleteEmployee(int id, EmployeePassword password) {
		// TODO Auto-generated method stub
		return null;
	}

	
	//getbyname
	@Override
	public List<Employee> getByName(String name) {


		List<Employee> employees = employeeRepository.findByName(name);
		
		if(employees.isEmpty())
		{
			throw new EmployeeNotFoundException("Employee Not found with name:"+name);
		}
		return employees;
	}

	
	
	
	//find  by salary

	@Override
	public List<Employee> findBySalaryGreater(double salary) {

		List<Employee> employees = employeeRepository.findBySalaryGreaterThan(salary);
		
		if(employees.isEmpty())
		{
			throw new EmployeeNotFoundException("Employee Not found with salary:"+salary);
		}
		return employees;
	}

	

}

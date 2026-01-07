package com.RESTAPI.rest;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.RESTAPI.entity.Employee;
import com.RESTAPI.entity.EmployeePassword;
import com.RESTAPI.service.EmployeeService;

@RestController
public class EmployeeRestController {

	@Autowired
	EmployeeService service;
	
	@PostMapping("/save")
	public ResponseEntity<String> saveEmployee(@RequestBody Employee employee)
	{
		String msg=service.saveEmployee(employee);
		
		return new ResponseEntity<String>(msg,HttpStatus.CREATED);
	}
	
	@GetMapping("/byid/{id}")
	public ResponseEntity<Employee> getById(@PathVariable Integer id)
	{
		Employee employee =service.getById(id);
		
		return new ResponseEntity<Employee>(employee,HttpStatus.OK);
	}
	
	
	//using Parm ...it change url only
	@GetMapping("/byid")
	public ResponseEntity<Employee> getById2(@RequestParam Integer id)
	{
		Employee employee =service.getById(id);
		
		return new ResponseEntity<Employee>(employee,HttpStatus.OK);
	}
	
	
	//get all employee
	
	@GetMapping("/all")
	public ResponseEntity<List<Employee>> getAll()
	{
	   List<Employee> allEmployees = service.getAllEmployees();
	   
	   return new ResponseEntity<List<Employee>>(allEmployees,HttpStatus.OK);
	}
	
	
	
	
    //Update the employee
	// update whole field
	@PutMapping("/update/{id}")  //it is used for update
	public ResponseEntity<String> update(@PathVariable Integer id,@RequestBody Employee employee)
	{
		String msg = service.updateEmployee(id, employee);
		
		return new ResponseEntity<String>(msg,HttpStatus.OK);
	}

	
	
	//update particular field
	
	//update only some field
	@PatchMapping("/update/{id}")
	public ResponseEntity<String> updatePassword(@PathVariable int id,@RequestBody EmployeePassword employee)
	{
		String updatePassword=service.updatePassword(id, employee);
		
		return new ResponseEntity<String>(updatePassword,HttpStatus.OK);
	}
	
	
	
	//Delete data
	
	//i will pass there respose in string
	//Angular- String response not used for delete
	//Angular-key- value
	
//	@DeleteMapping("/delete/{id}")
//	public ResponseEntity<String> delete(@PathVariable int id) {
//		
//		String msg=service.deleteEmployee(id);
//		
//		return new ResponseEntity<String>(msg,HttpStatus.OK);
//
//	}
	
	
	//Angular- String response not used for delete
		//Angular-key- value
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Map<String,String> > delete(@PathVariable int id) {
		
		Map<String,String> msg=service.deleteEmployee(id);
		
		return new ResponseEntity<Map<String,String> >(msg,HttpStatus.OK);

	}
	
	
	//getbyname
	
	@GetMapping("/byname")
	public ResponseEntity<List<Employee>> getByName(@RequestParam String name)
	{
		
		List<Employee> employees=service.getByName(name);
		
		   return new ResponseEntity<List<Employee>>(employees,HttpStatus.OK);

	}
	
	
	
	//getbysalary
	
	
	@GetMapping("/bysalarygt/{salary}")
	
	public ResponseEntity<List<Employee>> getBySalaryGt(@PathVariable double salary)
	{
		List<Employee> employees = service.findBySalaryGreater( salary);
		
		   return new ResponseEntity<List<Employee>>(employees,HttpStatus.OK);

	}
}



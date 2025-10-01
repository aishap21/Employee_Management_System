package com.company.employee_management;



import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class EmployeeService {


	
	private final EmployeeRepository repo;
	
	
	public EmployeeService(EmployeeRepository repo) {
		this.repo=repo;
	}
	
	
	public List<Employee> getAllEmployees(){
		return repo.findAll();	
	}
	
	
	public Employee SaveEmployee(Employee emp) {
		return repo.save(emp);
	}
	
	public Employee UpdateEmployee(Employee emp) {
		return repo.save(emp);
	}
	
	public void deleteEmployee(Long id) {
	      repo.deleteById(id);
	}
	
}

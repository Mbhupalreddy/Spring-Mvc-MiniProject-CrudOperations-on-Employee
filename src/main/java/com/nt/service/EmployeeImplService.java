package com.nt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.Employee22;
import com.nt.repository.EmployeeRepository;
@Service
public class EmployeeImplService implements IEmployeeMgmtService {

	@Autowired
	private EmployeeRepository empRepo;
	@Override
	public Iterable<Employee22> getAllEmployees() {
		return empRepo.findAll();
		 
	}
	@Override
	public String registerEmployee(Employee22 emp) {
		Employee22 empsave = empRepo.save(emp);
		return empsave+"employee save with id no::"+empsave.getEmpno();
	}
	@Override
	public Employee22 getEmployeeByNo(int eno) {
		 Employee22 emp = empRepo.findById(eno).orElseThrow(()->new IllegalArgumentException("No id found"));
		return emp;
	}
	@Override
	public String updateEmployee(Employee22 emp) {
		
		return "Employee is updated with having id value::"+empRepo.save(emp).getEmpno();
	}
	@Override
	public String deleteEmployeeById(int eid) {
		empRepo.deleteById(eid);
		return eid+"  Employee is deleted ";
	}

}

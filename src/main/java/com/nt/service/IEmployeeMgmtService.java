package com.nt.service;

import com.nt.entity.Employee22;

public interface IEmployeeMgmtService {

	public Iterable<Employee22> getAllEmployees();
	public String registerEmployee(Employee22 emp);
	public Employee22 getEmployeeByNo(int eno);
	public String updateEmployee(Employee22 emp);
	public String deleteEmployeeById(int  eid);
}

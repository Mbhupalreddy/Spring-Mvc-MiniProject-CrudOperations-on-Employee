package com.nt.contoller;

import java.util.Map;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.nt.entity.Employee22;
import com.nt.service.IEmployeeMgmtService;
@Controller
public class EmployeeOperationalController {
	
	@Autowired
	private	IEmployeeMgmtService  empService;
	
	@GetMapping("/")
	public String showHome() {
		//return Lvn
		return "home";
	}
	@GetMapping("/report")
	public String showEmployeeReport(Map<String,Object>map) {
		//use service
		Iterable<Employee22> itEmp = empService.getAllEmployees();
		//put result in model attributes
		map.put("empslist", itEmp);
		//return LVN
		return"show_employee_report";
	}
	@GetMapping("/emp_add")
	public String showFormSaveEmployee(@ModelAttribute("emp")Employee22 emp) {
		//return LVN
		return "register_employee";
	}
	@PostMapping("/emp_add")
	public String saveEmployee(@ModelAttribute("emp")Employee22 emp,
								RedirectAttributes attrs) {
		//use the Service 
		String msg = empService.registerEmployee(emp);
		
		//keep the  result in model attribute 
		attrs.addFlashAttribute("resultmsg", msg);
		//return LVN
		return "redirect:report";
	}
	@GetMapping("/emp_edit")
	public String showEditEmployeeFormPage(@RequestParam("no")int no,
											@ModelAttribute("emp") Employee22 emp) {
		//use service
		Employee22 emp1 = empService.getEmployeeByNo(no);
		//copy data
		BeanUtils.copyProperties(emp1, emp);
		//return lvn
		return "update_employee";
	}
	@PostMapping("/emp_edit")
	public String editEmpployee(RedirectAttributes attrs,
								@ModelAttribute("emp")Employee22 emp) {
		//use service
		String msg=empService.updateEmployee(emp);
		//add the result message as flash attributes
		attrs.addFlashAttribute("resultmsg",msg);
		//redirect the redirect
		return "redirect:report";
	}
	@GetMapping("/emp_delete")
	public String deleteEmployee(RedirectAttributes attrs,
								@RequestParam("no")int no) {
		//service
		String msg = empService.deleteEmployeeById(no);
		//keep the result in FlashAttribute
		attrs.addFlashAttribute("resultmsg", msg);
		//redirect the redirect
		return "redirect:report";
	}
	

}

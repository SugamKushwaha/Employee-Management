package com.employee.controllers;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.employee.entity.EmployeeEntity;
import com.employee.service.EmployeeServiceImpl;

import jakarta.servlet.http.HttpSession;


@Controller
public class EmployeeControllers {
	
	@Autowired
	private EmployeeServiceImpl employeeServiceImpl;
	

	

	@GetMapping("/")
	public String home(Model m) {
		 List<EmployeeEntity> e = employeeServiceImpl.getllEmployee();
		 m.addAttribute("em", e);
		return"index";
	}

	@GetMapping("/add-employee")
	public String addEMp() {
		return "add-employee";
	}
	
//	@PostMapping("/add-employees")
//	public String addEmployee(@ModelAttribute EmployeeEntity emp, HttpSession session,@RequestParam MultipartFile file) throws IOException{
//		
//String fileName = employeeServiceImpl.uploadFile(path, file);
//		if(fileName!=null) {
//			
//			System.out.println(fileName);
//		return fileName;
//		}
//		
//		   EmployeeEntity em= employeeServiceImpl.addEmployee(emp);
//		   if(em!=null) {
////			   session.setAttribute("msg", "Succesfully");
//			  
//		   }else {
//			   return "redirect:/";
//		   }
//		   
//		return"redirect:/";
//	}
	

	@Value("${project.poster}")
	private String path;
	
	@PostMapping("/add-employees")
	public String addEmployee(
	        @ModelAttribute EmployeeEntity emp,
	        @RequestParam("file") MultipartFile file,
	        HttpSession session
	) throws IOException {

	    // upload file
	    String fileName = employeeServiceImpl.uploadFile(path, file);

	    emp.setImg(fileName);     // ✔ Save file name in DB

	    employeeServiceImpl.addEmployee(emp);

	    return "redirect:/";
	}

	@GetMapping("/poster/{imageName}")
	@ResponseBody
	public ResponseEntity<byte[]> showImage(@PathVariable String imageName) throws IOException {

	    InputStream is = employeeServiceImpl.serveFile(path, imageName);
	    byte[] imageBytes = is.readAllBytes();

	    return ResponseEntity.ok().body(imageBytes);
	}

	
	@GetMapping("/update-employee/{id}")
	public String updateEMp(@PathVariable int id, Model m) {
		
	  EmployeeEntity em =	employeeServiceImpl.getById(id);
	  
	  m.addAttribute("emp",em);
		
		return "update-employee";
	}
	
//	@PostMapping("/updated")
//	public String updateEmployee(@ModelAttribute EmployeeEntity emp, HttpSession session){
//		   EmployeeEntity em= employeeServiceImpl.update(emp.getId(), emp);
//		   
//		   if(em!=null) {
////			   System.out.println(em);
//		   }
//		   
//		   return "redirect:/";
//	}
	
	@PostMapping("/updated")
	public String updateEmployee(
	        @ModelAttribute EmployeeEntity emp,
	        @RequestParam("file") MultipartFile file
	) throws IOException {

	    // Find old employee
	    EmployeeEntity oldEmp = employeeServiceImpl.getById(emp.getId());

	    if (!file.isEmpty()) {
	        // Upload new image
	        String fileName = employeeServiceImpl.uploadFile(path, file);
	        emp.setImg(fileName);  // update new image
	    } else {
	        // Keep old image
	        emp.setImg(oldEmp.getImg());
	    }

	    employeeServiceImpl.update(emp.getId(), emp);

	    return "redirect:/";
	}




	@GetMapping("/delete-employee/{id}")
	public String delete(@PathVariable("id") int id) {
		employeeServiceImpl.delete(id);
		
		return "redirect:/";
	}
	
//	@GetMapping("/view-employees")
//	public String viewAllEmployees(Model m) {
//	    m.addAttribute("em", employeeServiceImpl.getllEmployee());
//	    return "view-employee"; // Thymeleaf view
//	}

//	@GetMapping("/view-employees")
//	public String viewEmployees(@RequestParam(name = "sort", required = false, defaultValue = "id") String sort,
//	                            Model model) {
//
//	    List<EmployeeEntity> list = employeeServiceImpl.getAllSorted(sort);
//	    model.addAttribute("emps", list);
//	    model.addAttribute("sort", sort);
//	    model.addAttribute("em", employeeServiceImpl.getllEmployee());
//
//	    return "view-employee";
//	}
	@GetMapping("/view-employees")
	public String viewEmployees(@RequestParam(name = "sort", defaultValue = "id") String sort,
	                            Model model) {

	    List<EmployeeEntity> employees = employeeServiceImpl.getAllSorted(sort);

	    model.addAttribute("em", employees);
	    return "view-employee";
	}

	@GetMapping("/search")
	public String search(@RequestParam("keyword") String keyword, Model model) {

	    List<EmployeeEntity> list = employeeServiceImpl.searchByName(keyword);

	    model.addAttribute("em", list);
	    model.addAttribute("keyword", keyword);

	    return "view-employee";
	}



}


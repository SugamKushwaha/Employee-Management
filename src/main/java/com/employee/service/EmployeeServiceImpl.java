package com.employee.service;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Sort;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.employee.entity.EmployeeEntity;
import com.employee.repository.EmpolyeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService{
	
	@Autowired
	private EmpolyeeRepository empolyeeRepository;

	@Override
	public EmployeeEntity addEmployee(EmployeeEntity emp) {
		
		return empolyeeRepository.save(emp);
	}

	@Override
	public List<EmployeeEntity> getllEmployee() {
		
		return empolyeeRepository.findAll();
	}

	@Override
	public EmployeeEntity getById(int id) {
		
		return empolyeeRepository.findById(id).get();
	}

	@Override
	public EmployeeEntity update(int id, EmployeeEntity emp) {
		
		    Optional<EmployeeEntity> em = empolyeeRepository.findById(id);
		    
		    if(em.isPresent()) {
		    	EmployeeEntity empl = em.get();
		    	empl.setAddress(emp.getAddress());
		    	empl.setAge(emp.getAge());
		    	empl.setName(emp.getName());
		    	empl.setAbout(emp.getAbout());
		    	empl.setPhone(emp.getPhone());
		    	empl.setEmail(emp.getEmail());
		    	empl.setImg(emp.getImg());
		    	
		    return	empolyeeRepository.save(empl);
		    }
		    else {
		    	return null;
		    }
	}

	@Override
	public void delete(int id) {
		empolyeeRepository.deleteById(id);
	}
	
	
	@Override
	public String uploadFile(String path, MultipartFile file) throws IOException {
		
		// get name 
		String fileName = file.getOriginalFilename();
		
		//get path
		
		String filePath = path + File.separator+ fileName;
		
		// file object
		
		File f= new File(path);
		if(!f.exists()) {
			f.mkdirs();
		}
		
		// cope file
		
//		Files.copy(file.getInputStream(),Paths.get(filePath) , StandardCopyOption.REPLACE_EXISTING);
		  try (InputStream is = file.getInputStream()) {
		        Files.copy(is, Paths.get(filePath), StandardCopyOption.REPLACE_EXISTING);
		    }

		
		return fileName;
	}

	@Override
	public InputStream serveFile(String path, String fileName) throws FileNotFoundException {
		
		String filePath = path + File.separator + fileName;
		
		return new FileInputStream(filePath);
	}

	@Override
	public List<EmployeeEntity> getAllSorted(String field) {
	    return empolyeeRepository.findAll(Sort.by(field));
	}

	public List<EmployeeEntity> searchByName(String keyword) {
	    return empolyeeRepository.findByNameContainingIgnoreCase(keyword);
	}

}

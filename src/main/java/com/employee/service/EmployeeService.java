package com.employee.service;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Optional;

import org.springframework.web.multipart.MultipartFile;

import com.employee.entity.EmployeeEntity;
import com.employee.repository.EmpolyeeRepository;

public interface EmployeeService {

	public EmployeeEntity addEmployee(EmployeeEntity emp);
	
	public List<EmployeeEntity> getllEmployee();
	
    public EmployeeEntity getById(int id);
    
    public EmployeeEntity update(int id, EmployeeEntity emp);
    
    public void delete(int id);
    
public String uploadFile(String path, MultipartFile file) throws IOException;
	
	public InputStream serveFile(String path,String fileName)throws FileNotFoundException;

	public List<EmployeeEntity> getAllSorted(String field);

}

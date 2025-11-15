package com.employee.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.employee.entity.EmployeeEntity;

public interface EmpolyeeRepository extends JpaRepository<EmployeeEntity, Integer>{
	
	 List<EmployeeEntity> findByNameContainingIgnoreCase(String name);

}

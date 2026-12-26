package com.java25.dao;

import com.java25.persistence.dto.EmployeeDto;

import java.util.List;

public interface EmployeeDao {
    List<EmployeeDto> findEmployeeWithGreaterSalary();
}

package com.java25.dao;

import com.java25.persistence.dto.EmployeeDto;

import java.util.List;

public class HibernateEmployee extends GenericDao implements EmployeeDao{
    private final String Q_EMPLOYEE = "SELECT e.C09_EMPLOYEE_ID,\n" +
            "       e.C09_EMPLOYEE_NAME,\n" +
            "       e.C09_SALARY\n" +
            "    FROM T09_EMPLOYEE e\n" +
            "    JOIN T09_EMPLOYEE m\n" +
            "    ON m.C09_EMPLOYEE_ID = e.C09_MANAGER_ID\n" +
            "WHERE e.C09_SALARY > m.C09_SALARY";

    @Override
    public List<EmployeeDto> findEmployeeWithGreaterSalary() {
        return List.of();
    }
}

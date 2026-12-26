package service;

import java.util.List;

import dao.EmployeeDao;
import dao.HibernateEmployeeDao;
import persistence.Employee;

public class EmployeeServiceImpl implements EmployeeService {

	private final EmployeeDao employeeDao;

	public EmployeeServiceImpl() {
		this.employeeDao = new HibernateEmployeeDao();
	}

	@Override
	public List<Employee> getEmployeesWithHigherSalaryThanManager() {
		return employeeDao.getEmployeesWithHigherSalaryThanManager();
	}

}

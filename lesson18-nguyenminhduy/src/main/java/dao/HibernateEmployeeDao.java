package dao;

import java.util.List;

import org.hibernate.Session;

import persistence.Employee;

public class HibernateEmployeeDao extends GenericDao implements EmployeeDao {

	private static final String Q_GET_HIGHER_SALARY_THAN_MANAGER = ""
			+ "SELECT e\n"
			+ "  FROM Employee e\n"
			+ "  JOIN e.manager m\n"
			+ " WHERE e.salary > m.salary\n"
			+ " ORDER BY e.id ASC";

	@Override
	public List<Employee> getEmployeesWithHigherSalaryThanManager() {
		try (Session session = openSession()) {
			return session.createQuery(Q_GET_HIGHER_SALARY_THAN_MANAGER, Employee.class)
					.getResultList();
		}
	}

}

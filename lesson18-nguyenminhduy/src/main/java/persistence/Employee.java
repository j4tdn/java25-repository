package persistence;

import java.math.BigDecimal;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "t09_employee")
public class Employee {

	@Id
	@Column(name = "C09_EMPLOYEE_ID")
	private Long id;

	@Column(name = "C09_EMPLOYEE_NAME", nullable = false)
	private String name;

	@Column(name = "C09_EMPLOYEE_EMAIL", nullable = false)
	private String email;

	@Column(name = "C09_EMPLOYEE_PHONE", nullable = false)
	private String phone;

	@Column(name = "C09_SALARY", nullable = false)
	private BigDecimal salary;

	@Column(name = "C09_MANAGER_ID", insertable = false, updatable = false)
	private Long managerId;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "C09_MANAGER_ID", referencedColumnName = "C09_EMPLOYEE_ID")
	private Employee manager;

	public Employee() {
	}

	public Employee(Long id, String name, String email, String phone, BigDecimal salary, Long managerId) {
		this.id = id;
		this.name = name;
		this.email = email;
		this.phone = phone;
		this.salary = salary;
		this.managerId = managerId;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public BigDecimal getSalary() {
		return salary;
	}

	public void setSalary(BigDecimal salary) {
		this.salary = salary;
	}

	public Long getManagerId() {
		return managerId;
	}

	public void setManagerId(Long managerId) {
		this.managerId = managerId;
	}

	public Employee getManager() {
		return manager;
	}

	public void setManager(Employee manager) {
		this.manager = manager;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (!(o instanceof Employee that)) {
			return false;
		}
		return Objects.equals(getId(), that.getId());
	}

	@Override
	public int hashCode() {
		return Objects.hash(getId());
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", email=" + email + ", phone=" + phone + ", salary=" + salary
				+ ", managerId=" + managerId + "]";
	}

}

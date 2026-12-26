package persistence;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "t09_employee")
public class Employee {

    @Id
    @Column(name = "C09_EMPLOYEE_ID")
    private Long id;

    @Column(name = "C09_EMPLOYEE_NAME")
    private String name;

    @Column(name = "C09_SALARY")
    private BigDecimal salary;

    @Column(name = "C09_MANAGER_ID")
    private Long managerId;

    public Employee() {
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
}

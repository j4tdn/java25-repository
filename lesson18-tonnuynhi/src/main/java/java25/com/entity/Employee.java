package java25.com.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "t09_employee")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "C09_EMPLOYEE_ID")
    private Integer id;

    @Column(name = "C09_NAME")
    private String name;

    @Column(name = "C09_SALARY", precision = 15, scale = 2)
    private BigDecimal salary;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "C09_MANAGER_ID")
    private Employee manager;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public BigDecimal getSalary() { return salary; }
    public void setSalary(BigDecimal salary) { this.salary = salary; }
    public Employee getManager() { return manager; }
    public void setManager(Employee manager) { this.manager = manager; }
}

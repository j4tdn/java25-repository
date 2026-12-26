package entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "t09_employee")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "C09_EMPLOYEE_ID")
    private Integer id;

    @Column(name = "C09_EMPLOYEE_NAME", nullable = false)
    private String name;

    @Column(name = "C09_EMPLOYEE_EMAIL", nullable = false, unique = true)
    private String email;

    @Column(name = "C09_EMPLOYEE_PHONE", nullable = false, unique = true, length = 50)
    private String phone;

    @Column(name = "C09_SALARY", nullable = false, precision = 17, scale = 2)
    private BigDecimal salary;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "C09_MANAGER_ID")
    private Employee manager;

    public Employee() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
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

    public Employee getManager() {
        return manager;
    }

    public void setManager(Employee manager) {
        this.manager = manager;
    }

    @Override
    public String toString() {
        Integer managerId = manager != null ? manager.getId() : null;
        return "Employee{id=" + id
                + ", name='" + name + "'"
                + ", email='" + email + "'"
                + ", phone='" + phone + "'"
                + ", salary=" + salary
                + ", managerId=" + managerId
                + "}";
    }
}

package com.java25.persistence.dto;

// DOan nay gan het gio cho em lam Dto nha anh Quyen
public class EmployeeDto {
    private Long id;
    private Long name;
    private Double salary;

    public EmployeeDto() {
    }

    public EmployeeDto(Long id, Long name, Double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getName() {
        return name;
    }

    public void setName(Long name) {
        this.name = name;
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "EmployeeDto{" +
                "id=" + id +
                ", name=" + name +
                ", salary=" + salary +
                '}';
    }
}

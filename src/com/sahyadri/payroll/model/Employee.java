package com.sahyadri.payroll.model;

import java.util.Date;

public class Employee {
    private int empId;
    private String empName;
    private String email;
    private String phone;
    private String department;
    private String designation;
    private Date dateOfJoining;
    private double basicSalary;
    private String status;

    public Employee() {}

    public Employee(int empId, String empName, String email, String phone,
                   String department, String designation, Date dateOfJoining,
                   double basicSalary, String status) {
        this.empId = empId;
        this.empName = empName;
        this.email = email;
        this.phone = phone;
        this.department = department;
        this.designation = designation;
        this.dateOfJoining = dateOfJoining;
        this.basicSalary = basicSalary;
        this.status = status;
    }

    // Getters and Setters
    public int getEmpId() { return empId; }
    public void setEmpId(int empId) { this.empId = empId; }

    public String getEmpName() { return empName; }
    public void setEmpName(String empName) { this.empName = empName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }

    public Date getDateOfJoining() { return dateOfJoining; }
    public void setDateOfJoining(Date dateOfJoining) { this.dateOfJoining = dateOfJoining; }

    public double getBasicSalary() { return basicSalary; }
    public void setBasicSalary(double basicSalary) { this.basicSalary = basicSalary; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

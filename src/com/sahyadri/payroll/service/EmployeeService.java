package com.sahyadri.payroll.service;

import com.sahyadri.payroll.database.DatabaseConnection;
import com.sahyadri.payroll.model.Employee;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeService {

    public boolean addEmployee(Employee employee) {
        String query = "INSERT INTO employees (emp_name, email, phone, department, " +
                      "designation, date_of_joining, basic_salary, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, employee.getEmpName());
            pstmt.setString(2, employee.getEmail());
            pstmt.setString(3, employee.getPhone());
            pstmt.setString(4, employee.getDepartment());
            pstmt.setString(5, employee.getDesignation());
            pstmt.setDate(6, new java.sql.Date(employee.getDateOfJoining().getTime()));
            pstmt.setDouble(7, employee.getBasicSalary());
            pstmt.setString(8, employee.getStatus());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Employee getEmployeeById(int empId) {
        String query = "SELECT * FROM employees WHERE emp_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, empId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return extractEmployee(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Employee> getAllEmployees() {
        List<Employee> employees = new ArrayList<>();
        String query = "SELECT * FROM employees WHERE status = 'active'";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                employees.add(extractEmployee(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return employees;
    }

    public boolean updateEmployee(Employee employee) {
        String query = "UPDATE employees SET emp_name = ?, email = ?, phone = ?, " +
                      "department = ?, designation = ?, basic_salary = ?, status = ? WHERE emp_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, employee.getEmpName());
            pstmt.setString(2, employee.getEmail());
            pstmt.setString(3, employee.getPhone());
            pstmt.setString(4, employee.getDepartment());
            pstmt.setString(5, employee.getDesignation());
            pstmt.setDouble(6, employee.getBasicSalary());
            pstmt.setString(7, employee.getStatus());
            pstmt.setInt(8, employee.getEmpId());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    private Employee extractEmployee(ResultSet rs) throws SQLException {
        Employee emp = new Employee();
        emp.setEmpId(rs.getInt("emp_id"));
        emp.setEmpName(rs.getString("emp_name"));
        emp.setEmail(rs.getString("email"));
        emp.setPhone(rs.getString("phone"));
        emp.setDepartment(rs.getString("department"));
        emp.setDesignation(rs.getString("designation"));
        emp.setDateOfJoining(rs.getDate("date_of_joining"));
        emp.setBasicSalary(rs.getDouble("basic_salary"));
        emp.setStatus(rs.getString("status"));
        return emp;
    }
}

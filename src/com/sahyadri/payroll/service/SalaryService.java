package com.sahyadri.payroll.service;

import com.sahyadri.payroll.database.DatabaseConnection;
import com.sahyadri.payroll.model.Salary;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SalaryService {

    public boolean saveSalary(Salary salary) {
        String query = "INSERT INTO salary_details (emp_id, month, year, basic_salary, hra, da, " +
                      "gross_salary, pf_employee, pf_employer, professional_tax, income_tax, " +
                      "total_deductions, net_salary, days_worked, payment_date) " +
                      "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, NOW())";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, salary.getEmpId());
            pstmt.setInt(2, salary.getMonth());
            pstmt.setInt(3, salary.getYear());
            pstmt.setDouble(4, salary.getBasicSalary());
            pstmt.setDouble(5, salary.getHra());
            pstmt.setDouble(6, salary.getDa());
            pstmt.setDouble(7, salary.getGrossSalary());
            pstmt.setDouble(8, salary.getPfEmployee());
            pstmt.setDouble(9, salary.getPfEmployer());
            pstmt.setDouble(10, salary.getProfessionalTax());
            pstmt.setDouble(11, salary.getIncomeTax());
            pstmt.setDouble(12, salary.getTotalDeductions());
            pstmt.setDouble(13, salary.getNetSalary());
            pstmt.setInt(14, salary.getDaysWorked());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Salary getSalary(int empId, int month, int year) {
        String query = "SELECT * FROM salary_details WHERE emp_id = ? AND month = ? AND year = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, empId);
            pstmt.setInt(2, month);
            pstmt.setInt(3, year);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return extractSalary(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Salary> getEmployeeSalaries(int empId) {
        List<Salary> salaries = new ArrayList<>();
        String query = "SELECT * FROM salary_details WHERE emp_id = ? ORDER BY year DESC, month DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, empId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                salaries.add(extractSalary(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return salaries;
    }

    private Salary extractSalary(ResultSet rs) throws SQLException {
        Salary salary = new Salary();
        salary.setSalaryId(rs.getInt("salary_id"));
        salary.setEmpId(rs.getInt("emp_id"));
        salary.setMonth(rs.getInt("month"));
        salary.setYear(rs.getInt("year"));
        salary.setBasicSalary(rs.getDouble("basic_salary"));
        salary.setHra(rs.getDouble("hra"));
        salary.setDa(rs.getDouble("da"));
        salary.setGrossSalary(rs.getDouble("gross_salary"));
        salary.setPfEmployee(rs.getDouble("pf_employee"));
        salary.setPfEmployer(rs.getDouble("pf_employer"));
        salary.setProfessionalTax(rs.getDouble("professional_tax"));
        salary.setIncomeTax(rs.getDouble("income_tax"));
        salary.setTotalDeductions(rs.getDouble("total_deductions"));
        salary.setNetSalary(rs.getDouble("net_salary"));
        salary.setDaysWorked(rs.getInt("days_worked"));
        return salary;
    }
}

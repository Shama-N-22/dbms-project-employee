package com.sahyadri.payroll.model;

public class Salary {
    private int salaryId;
    private int empId;
    private int month;
    private int year;
    private double basicSalary;
    private double hra;
    private double da;
    private double grossSalary;
    private double pfEmployee;
    private double pfEmployer;
    private double professionalTax;
    private double incomeTax;
    private double totalDeductions;
    private double netSalary;
    private int daysWorked;

    public Salary() {}

    // Getters and Setters
    public int getSalaryId() { return salaryId; }
    public void setSalaryId(int salaryId) { this.salaryId = salaryId; }

    public int getEmpId() { return empId; }
    public void setEmpId(int empId) { this.empId = empId; }

    public int getMonth() { return month; }
    public void setMonth(int month) { this.month = month; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public double getBasicSalary() { return basicSalary; }
    public void setBasicSalary(double basicSalary) { this.basicSalary = basicSalary; }

    public double getHra() { return hra; }
    public void setHra(double hra) { this.hra = hra; }

    public double getDa() { return da; }
    public void setDa(double da) { this.da = da; }

    public double getGrossSalary() { return grossSalary; }
    public void setGrossSalary(double grossSalary) { this.grossSalary = grossSalary; }

    public double getPfEmployee() { return pfEmployee; }
    public void setPfEmployee(double pfEmployee) { this.pfEmployee = pfEmployee; }

    public double getPfEmployer() { return pfEmployer; }
    public void setPfEmployer(double pfEmployer) { this.pfEmployer = pfEmployer; }

    public double getProfessionalTax() { return professionalTax; }
    public void setProfessionalTax(double professionalTax) { this.professionalTax = professionalTax; }

    public double getIncomeTax() { return incomeTax; }
    public void setIncomeTax(double incomeTax) { this.incomeTax = incomeTax; }

    public double getTotalDeductions() { return totalDeductions; }
    public void setTotalDeductions(double totalDeductions) { this.totalDeductions = totalDeductions; }

    public double getNetSalary() { return netSalary; }
    public void setNetSalary(double netSalary) { this.netSalary = netSalary; }

    public int getDaysWorked() { return daysWorked; }
    public void setDaysWorked(int daysWorked) { this.daysWorked = daysWorked; }
}

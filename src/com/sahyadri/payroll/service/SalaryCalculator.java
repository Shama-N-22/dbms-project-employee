package com.sahyadri.payroll.service;

import com.sahyadri.payroll.model.Salary;

public class SalaryCalculator {

    // Constants for salary calculation
    private static final double HRA_PERCENTAGE = 0.40; // 40% of basic
    private static final double DA_PERCENTAGE = 0.20;  // 20% of basic
    private static final double PF_PERCENTAGE = 0.12;  // 12% for both employee and employer

    /**
     * Calculate complete salary with all allowances and deductions
     */
    public static Salary calculateSalary(int empId, double basicSalary, int daysWorked,
                                        int month, int year) {
        Salary salary = new Salary();
        salary.setEmpId(empId);
        salary.setMonth(month);
        salary.setYear(year);
        salary.setDaysWorked(daysWorked);

        // Prorate basic salary based on days worked
        double proratedBasic = (basicSalary / 30) * daysWorked;
        salary.setBasicSalary(proratedBasic);

        // Calculate allowances
        double hra = proratedBasic * HRA_PERCENTAGE;
        double da = proratedBasic * DA_PERCENTAGE;
        salary.setHra(hra);
        salary.setDa(da);

        // Calculate gross salary
        double grossSalary = proratedBasic + hra + da;
        salary.setGrossSalary(grossSalary);

        // Calculate deductions
        double pfEmployee = proratedBasic * PF_PERCENTAGE;
        double pfEmployer = proratedBasic * PF_PERCENTAGE;
        double professionalTax = calculateProfessionalTax(grossSalary);
        double incomeTax = calculateIncomeTax(grossSalary * 12); // Annual calculation

        salary.setPfEmployee(pfEmployee);
        salary.setPfEmployer(pfEmployer);
        salary.setProfessionalTax(professionalTax);
        salary.setIncomeTax(incomeTax / 12); // Monthly deduction

        // Calculate total deductions
        double totalDeductions = pfEmployee + professionalTax + (incomeTax / 12);
        salary.setTotalDeductions(totalDeductions);

        // Calculate net salary
        double netSalary = grossSalary - totalDeductions;
        salary.setNetSalary(netSalary);

        return salary;
    }

    /**
     * Calculate Professional Tax as per Karnataka state rules
     */
    private static double calculateProfessionalTax(double monthlyGross) {
        if (monthlyGross <= 15000) {
            return 0;
        } else if (monthlyGross <= 20000) {
            return 150;
        } else {
            return 200;
        }
    }

    /**
     * Calculate Income Tax as per Karnataka/Indian tax slabs (simplified)
     * Based on annual income
     */
    private static double calculateIncomeTax(double annualIncome) {
        double tax = 0;
        double taxableIncome = annualIncome - 50000; // Standard deduction

        if (taxableIncome <= 250000) {
            tax = 0;
        } else if (taxableIncome <= 500000) {
            tax = (taxableIncome - 250000) * 0.05;
        } else if (taxableIncome <= 1000000) {
            tax = 12500 + (taxableIncome - 500000) * 0.20;
        } else {
            tax = 112500 + (taxableIncome - 1000000) * 0.30;
        }

        return tax;
    }
}

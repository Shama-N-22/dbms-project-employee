package com.sahyadri.payroll.ui;

import com.sahyadri.payroll.model.Employee;
import com.sahyadri.payroll.model.Salary;
import com.sahyadri.payroll.service.EmployeeService;
import com.sahyadri.payroll.service.SalaryCalculator;
import com.sahyadri.payroll.service.SalaryService;

import javax.swing.*;
import java.awt.*;
import java.util.Calendar;

public class SalaryProcessingFrame extends JFrame {
    private EmployeeService employeeService;
    private SalaryService salaryService;

    private JComboBox<String> employeeCombo;
    private JTextField monthField, yearField, daysWorkedField;
    private JTextArea resultArea;

    public SalaryProcessingFrame() {
        employeeService = new EmployeeService();
        salaryService = new SalaryService();

        setTitle("Salary Processing");
        setSize(700, 500);
        setLocationRelativeTo(null);

        initComponents();
    }

    private void initComponents() {
        setLayout(new BorderLayout(10, 10));

        // Input Panel
        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Salary Processing"));

        inputPanel.add(new JLabel("Select Employee:"));
        employeeCombo = new JComboBox<>();
        loadEmployees();
        inputPanel.add(employeeCombo);

        inputPanel.add(new JLabel("Month (1-12):"));
        monthField = new JTextField(String.valueOf(Calendar.getInstance().get(Calendar.MONTH) + 1));
        inputPanel.add(monthField);

        inputPanel.add(new JLabel("Year:"));
        yearField = new JTextField(String.valueOf(Calendar.getInstance().get(Calendar.YEAR)));
        inputPanel.add(yearField);

        inputPanel.add(new JLabel("Days Worked (max 30):"));
        daysWorkedField = new JTextField("30");
        inputPanel.add(daysWorkedField);

        JButton calculateButton = new JButton("Calculate Salary");
        calculateButton.addActionListener(e -> calculateSalary());
        inputPanel.add(calculateButton);

        JButton saveButton = new JButton("Save Salary");
        saveButton.addActionListener(e -> saveSalary());
        inputPanel.add(saveButton);

        add(inputPanel, BorderLayout.NORTH);

        // Result Panel
        resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(resultArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Salary Details"));
        add(scrollPane, BorderLayout.CENTER);
    }

    private void loadEmployees() {
        employeeCombo.removeAllItems();
        for (Employee emp : employeeService.getAllEmployees()) {
            employeeCombo.addItem(emp.getEmpId() + " - " + emp.getEmpName());
        }
    }

    private void calculateSalary() {
        try {
            String selected = (String) employeeCombo.getSelectedItem();
            if (selected == null) {
                JOptionPane.showMessageDialog(this, "Please select an employee");
                return;
            }

            int empId = Integer.parseInt(selected.split(" - ")[0]);
            int month = Integer.parseInt(monthField.getText());
            int year = Integer.parseInt(yearField.getText());
            int daysWorked = Integer.parseInt(daysWorkedField.getText());

            Employee emp = employeeService.getEmployeeById(empId);
            if (emp == null) {
                JOptionPane.showMessageDialog(this, "Employee not found");
                return;
            }

            Salary salary = SalaryCalculator.calculateSalary(empId, emp.getBasicSalary(),
                    daysWorked, month, year);

            displaySalary(emp, salary);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void displaySalary(Employee emp, Salary salary) {
        StringBuilder sb = new StringBuilder();
        sb.append("========================================\n");
        sb.append("         SALARY SLIP\n");
        sb.append("========================================\n\n");
        sb.append(String.format("Employee: %s (ID: %d)\n", emp.getEmpName(), emp.getEmpId()));
        sb.append(String.format("Department: %s\n", emp.getDepartment()));
        sb.append(String.format("Designation: %s\n", emp.getDesignation()));
        sb.append(String.format("Month/Year: %02d/%d\n", salary.getMonth(), salary.getYear()));
        sb.append(String.format("Days Worked: %d\n\n", salary.getDaysWorked()));

        sb.append("EARNINGS:\n");
        sb.append(String.format("  Basic Salary:     %.2f\n", salary.getBasicSalary()));
        sb.append(String.format("  HRA (40%%):        %.2f\n", salary.getHra()));
        sb.append(String.format("  DA (20%%):         %.2f\n", salary.getDa()));
        sb.append("----------------------------------------\n");
        sb.append(String.format("  Gross Salary:     %.2f\n\n", salary.getGrossSalary()));

        sb.append("DEDUCTIONS:\n");
        sb.append(String.format("  PF (12%%):         %.2f\n", salary.getPfEmployee()));
        sb.append(String.format("  Professional Tax: %.2f\n", salary.getProfessionalTax()));
        sb.append(String.format("  Income Tax:       %.2f\n", salary.getIncomeTax()));
        sb.append("----------------------------------------\n");
        sb.append(String.format("  Total Deductions: %.2f\n\n", salary.getTotalDeductions()));

        sb.append("========================================\n");
        sb.append(String.format("  NET SALARY:       %.2f\n", salary.getNetSalary()));
        sb.append("========================================\n");

        resultArea.setText(sb.toString());
    }

    private void saveSalary() {
        try {
            String selected = (String) employeeCombo.getSelectedItem();
            if (selected == null) {
                JOptionPane.showMessageDialog(this, "Please select an employee");
                return;
            }

            int empId = Integer.parseInt(selected.split(" - ")[0]);
            int month = Integer.parseInt(monthField.getText());
            int year = Integer.parseInt(yearField.getText());
            int daysWorked = Integer.parseInt(daysWorkedField.getText());

            Employee emp = employeeService.getEmployeeById(empId);
            Salary salary = SalaryCalculator.calculateSalary(empId, emp.getBasicSalary(),
                    daysWorked, month, year);

            if (salaryService.saveSalary(salary)) {
                JOptionPane.showMessageDialog(this, "Salary saved successfully!");
            } else {
                JOptionPane.showMessageDialog(this, "Failed to save salary",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}

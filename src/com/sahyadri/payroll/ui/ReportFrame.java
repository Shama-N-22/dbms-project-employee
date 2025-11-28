package com.sahyadri.payroll.ui;

import com.sahyadri.payroll.model.Employee;
import com.sahyadri.payroll.model.Salary;
import com.sahyadri.payroll.service.EmployeeService;
import com.sahyadri.payroll.service.SalaryService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ReportFrame extends JFrame {
    private EmployeeService employeeService;
    private SalaryService salaryService;

    private JComboBox<String> employeeCombo;
    private JTable reportTable;
    private DefaultTableModel tableModel;

    public ReportFrame() {
        employeeService = new EmployeeService();
        salaryService = new SalaryService();

        setTitle("Salary Reports");
        setSize(900, 500);
        setLocationRelativeTo(null);

        initComponents();
    }

    private void initComponents() {
        setLayout(new BorderLayout(10, 10));

        // Control Panel
        JPanel controlPanel = new JPanel(new FlowLayout());
        controlPanel.setBorder(BorderFactory.createTitledBorder("Select Employee"));

        employeeCombo = new JComboBox<>();
        loadEmployees();
        controlPanel.add(new JLabel("Employee:"));
        controlPanel.add(employeeCombo);

        JButton viewButton = new JButton("View Salary History");
        viewButton.addActionListener(e -> viewSalaryHistory());
        controlPanel.add(viewButton);

        add(controlPanel, BorderLayout.NORTH);

        // Table Panel
        String[] columns = {"Month", "Year", "Days", "Basic", "HRA", "DA", "Gross",
                "PF", "Prof Tax", "Income Tax", "Deductions", "Net Salary"};
        tableModel = new DefaultTableModel(columns, 0);
        reportTable = new JTable(tableModel);
        reportTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        JScrollPane scrollPane = new JScrollPane(reportTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Salary History"));
        add(scrollPane, BorderLayout.CENTER);

        // Summary Panel
        JPanel summaryPanel = new JPanel();
        summaryPanel.setBorder(BorderFactory.createTitledBorder("Summary"));
        add(summaryPanel, BorderLayout.SOUTH);
    }

    private void loadEmployees() {
        employeeCombo.removeAllItems();
        for (Employee emp : employeeService.getAllEmployees()) {
            employeeCombo.addItem(emp.getEmpId() + " - " + emp.getEmpName());
        }
    }

    private void viewSalaryHistory() {
        try {
            String selected = (String) employeeCombo.getSelectedItem();
            if (selected == null) {
                JOptionPane.showMessageDialog(this, "Please select an employee");
                return;
            }

            int empId = Integer.parseInt(selected.split(" - ")[0]);
            tableModel.setRowCount(0);

            List<Salary> salaries = salaryService.getEmployeeSalaries(empId);

            if (salaries.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No salary records found for this employee");
                return;
            }

            for (Salary salary : salaries) {
                tableModel.addRow(new Object[]{
                        salary.getMonth(),
                        salary.getYear(),
                        salary.getDaysWorked(),
                        String.format("%.2f", salary.getBasicSalary()),
                        String.format("%.2f", salary.getHra()),
                        String.format("%.2f", salary.getDa()),
                        String.format("%.2f", salary.getGrossSalary()),
                        String.format("%.2f", salary.getPfEmployee()),
                        String.format("%.2f", salary.getProfessionalTax()),
                        String.format("%.2f", salary.getIncomeTax()),
                        String.format("%.2f", salary.getTotalDeductions()),
                        String.format("%.2f", salary.getNetSalary())
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}

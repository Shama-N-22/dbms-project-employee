package com.sahyadri.payroll.ui;

import com.sahyadri.payroll.model.Employee;
import com.sahyadri.payroll.service.EmployeeService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class EmployeeManagementFrame extends JFrame {
    private EmployeeService employeeService;
    private JTable employeeTable;
    private DefaultTableModel tableModel;

    private JTextField nameField, emailField, phoneField, departmentField;
    private JTextField designationField, salaryField, dateField;

    public EmployeeManagementFrame() {
        employeeService = new EmployeeService();

        setTitle("Employee Management");
        setSize(900, 600);
        setLocationRelativeTo(null);

        initComponents();
        loadEmployees();
    }

    private void initComponents() {
        setLayout(new BorderLayout(10, 10));

        // Form Panel
        JPanel formPanel = new JPanel(new GridLayout(8, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createTitledBorder("Employee Details"));

        formPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        formPanel.add(nameField);

        formPanel.add(new JLabel("Email:"));
        emailField = new JTextField();
        formPanel.add(emailField);

        formPanel.add(new JLabel("Phone:"));
        phoneField = new JTextField();
        formPanel.add(phoneField);

        formPanel.add(new JLabel("Department:"));
        departmentField = new JTextField();
        formPanel.add(departmentField);

        formPanel.add(new JLabel("Designation:"));
        designationField = new JTextField();
        formPanel.add(designationField);

        formPanel.add(new JLabel("Basic Salary:"));
        salaryField = new JTextField();
        formPanel.add(salaryField);

        formPanel.add(new JLabel("Date of Joining (YYYY-MM-DD):"));
        dateField = new JTextField();
        formPanel.add(dateField);

        JButton addButton = new JButton("Add Employee");
        addButton.addActionListener(e -> addEmployee());
        formPanel.add(addButton);

        JButton clearButton = new JButton("Clear");
        clearButton.addActionListener(e -> clearFields());
        formPanel.add(clearButton);

        add(formPanel, BorderLayout.NORTH);

        // Table Panel
        String[] columns = {"ID", "Name", "Email", "Phone", "Department", "Designation", "Salary"};
        tableModel = new DefaultTableModel(columns, 0);
        employeeTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(employeeTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Employee List"));
        add(scrollPane, BorderLayout.CENTER);
    }

    private void addEmployee() {
        try {
            Employee emp = new Employee();
            emp.setEmpName(nameField.getText());
            emp.setEmail(emailField.getText());
            emp.setPhone(phoneField.getText());
            emp.setDepartment(departmentField.getText());
            emp.setDesignation(designationField.getText());
            emp.setBasicSalary(Double.parseDouble(salaryField.getText()));
            emp.setDateOfJoining(new SimpleDateFormat("yyyy-MM-dd").parse(dateField.getText()));
            emp.setStatus("active");

            if (employeeService.addEmployee(emp)) {
                JOptionPane.showMessageDialog(this, "Employee added successfully!");
                clearFields();
                loadEmployees();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add employee", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid input: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadEmployees() {
        tableModel.setRowCount(0);
        List<Employee> employees = employeeService.getAllEmployees();

        for (Employee emp : employees) {
            tableModel.addRow(new Object[]{
                    emp.getEmpId(),
                    emp.getEmpName(),
                    emp.getEmail(),
                    emp.getPhone(),
                    emp.getDepartment(),
                    emp.getDesignation(),
                    emp.getBasicSalary()
            });
        }
    }

    private void clearFields() {
        nameField.setText("");
        emailField.setText("");
        phoneField.setText("");
        departmentField.setText("");
        designationField.setText("");
        salaryField.setText("");
        dateField.setText("");
    }
}

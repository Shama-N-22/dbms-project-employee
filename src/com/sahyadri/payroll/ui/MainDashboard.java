package com.sahyadri.payroll.ui;

import javax.swing.*;
import java.awt.*;

public class MainDashboard extends JFrame {

    public MainDashboard() {
        setTitle("Sahyadri Payroll System - Dashboard");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
    }

    private void initComponents() {
        setLayout(new BorderLayout());

        // Title Panel
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(41, 128, 185));
        JLabel titleLabel = new JLabel("HR & Payroll Management System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        titlePanel.add(titleLabel);
        add(titlePanel, BorderLayout.NORTH);

        // Menu Panel
        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new GridLayout(3, 2, 20, 20));
        menuPanel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        // Employee Management Button
        JButton empButton = createMenuButton("Employee Management");
        empButton.addActionListener(e -> new EmployeeManagementFrame().setVisible(true));
        menuPanel.add(empButton);

        // Salary Processing Button
        JButton salaryButton = createMenuButton("Salary Processing");
        salaryButton.addActionListener(e -> new SalaryProcessingFrame().setVisible(true));
        menuPanel.add(salaryButton);

        // Attendance Button
        JButton attendanceButton = createMenuButton("Attendance");
        attendanceButton.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "Attendance module coming soon!"));
        menuPanel.add(attendanceButton);

        // Leave Management Button
        JButton leaveButton = createMenuButton("Leave Management");
        leaveButton.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "Leave management module coming soon!"));
        menuPanel.add(leaveButton);

        // Reports Button
        JButton reportsButton = createMenuButton("Reports");
        reportsButton.addActionListener(e -> new ReportFrame().setVisible(true));
        menuPanel.add(reportsButton);

        // Exit Button
        JButton exitButton = createMenuButton("Exit");
        exitButton.setBackground(new Color(231, 76, 60));
        exitButton.addActionListener(e -> System.exit(0));
        menuPanel.add(exitButton);

        add(menuPanel, BorderLayout.CENTER);
    }

    private JButton createMenuButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setBackground(new Color(52, 152, 219));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createRaisedBevelBorder());
        return button;
    }
}

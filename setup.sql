-- Initial Setup Script for Sahyadri Payroll System
-- Run this after creating the database schema

USE sahyadri_payroll;

-- Insert default admin user
-- Default credentials: admin / admin123
INSERT INTO users (username, password, role, emp_id) VALUES
('admin', 'admin123', 'admin', NULL);

-- Sample employee data (optional)
INSERT INTO employees (emp_name, email, phone, department, designation, date_of_joining, basic_salary, status) VALUES
('Dr. Rajesh Kumar', 'rajesh.kumar@sahyadri.edu', '9876543210', 'Computer Science', 'Professor', '2020-06-01', 60000, 'active'),
('Ms. Priya Sharma', 'priya.sharma@sahyadri.edu', '9876543211', 'Human Resources', 'HR Manager', '2019-03-15', 45000, 'active'),
('Mr. Amit Patil', 'amit.patil@sahyadri.edu', '9876543212', 'Accounts', 'Accountant', '2021-01-10', 35000, 'active');

-- Display message
SELECT 'Database setup completed successfully!' AS Message;
SELECT 'Default login - Username: admin, Password: admin123' AS Login_Info;

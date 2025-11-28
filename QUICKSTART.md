# Sahyadri Payroll System - Quick Start Guide

## ✅ Setup Complete!

Your HR and Payroll Management System is ready to use.

## Running the Application

**Option 1 - Using the run script:**
```bash
./RUN.sh
```

**Option 2 - Manual command:**
```bash
java -cp "bin:lib/mysql-connector-java.jar" com.sahyadri.payroll.ui.LoginFrame
```

## Login Credentials

**Default Admin Account:**
- Username: `admin`
- Password: `admin123`

## Sample Employees

Three sample employees have been created:
1. **Dr. Rajesh Kumar** - Professor (Computer Science) - ₹60,000
2. **Ms. Priya Sharma** - HR Manager - ₹45,000
3. **Mr. Amit Patil** - Accountant - ₹35,000

## Features Available

1. **Employee Management**
   - Add new employees
   - View employee list
   - Update employee details

2. **Salary Processing**
   - Calculate monthly salaries
   - Automatic calculation of:
     - HRA (40% of basic)
     - DA (20% of basic)
     - PF (12% for employee & employer)
     - Professional Tax (Karnataka rules)
     - Income Tax (Indian tax slabs)
   - Save salary records

3. **Reports**
   - View salary history for employees
   - Export and analyze payroll data

## Managing MySQL

**Start MySQL:**
```bash
/opt/homebrew/opt/mysql/bin/mysql.server start
```

**Stop MySQL:**
```bash
/opt/homebrew/opt/mysql/bin/mysql.server stop
```

**Access MySQL CLI:**
```bash
/opt/homebrew/opt/mysql/bin/mysql -u root sahyadri_payroll
```

## Recompiling After Changes

If you modify the source code:
```bash
javac -cp "lib/mysql-connector-java.jar" -d bin src/com/sahyadri/payroll/**/*.java
```

## Project Structure

```
db-shams/
├── src/                 # Java source files
├── bin/                 # Compiled class files
├── lib/                 # MySQL JDBC driver
├── schema.sql          # Database schema
├── setup.sql           # Initial data
├── RUN.sh              # Run script
└── CLAUDE.md           # Project documentation
```

## Troubleshooting

**Application won't start:**
- Make sure MySQL is running
- Check database connection in `src/com/sahyadri/payroll/database/DatabaseConnection.java`

**Can't login:**
- Username: admin
- Password: admin123
- Make sure `setup.sql` was executed

**Database errors:**
- Restart MySQL
- Check if tables exist: `/opt/homebrew/opt/mysql/bin/mysql -u root sahyadri_payroll -e "SHOW TABLES;"`

## Next Steps

1. Login with admin credentials
2. Add your employees
3. Process monthly salaries
4. Generate reports

For detailed project information, see `CLAUDE.md` and `SETUP.txt`.

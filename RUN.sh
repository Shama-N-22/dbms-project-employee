#!/bin/bash
# Sahyadri Payroll System - Run Script

# Make sure MySQL is running
if ! pgrep -x "mysqld" > /dev/null; then
    echo "Starting MySQL..."
    /opt/homebrew/opt/mysql/bin/mysql.server start
    sleep 2
fi

# Run the application
echo "Launching Sahyadri Payroll System..."
java -cp "bin:lib/mysql-connector-java.jar" com.sahyadri.payroll.ui.LoginFrame

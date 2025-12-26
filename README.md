🧾 Payroll & HR Management System (Java + MySQL)

A Payroll & HR Management System developed using Java, JDBC, and MySQL to manage employee records, payroll processing, and salary calculations with tax and allowance deductions.

🚀 Features

Employee record management (Add employees)

Payroll calculation with:

Tax deduction

Allowance addition

JDBC-based database connectivity

Modular DAO-based architecture

Console-based output (easy to extend to GUI)

🛠️ Technologies Used

Java

JDBC

MySQL

OOP Principles

SQL

📂 Project Structure
PayrollHRSystem/
└── src/
    └── payroll/
        ├── DBConnection.java
        ├── Employee.java
        ├── EmployeeDAO.java
        ├── PayrollService.java
        └── Main.java

🗄️ Database Setup
1️⃣ Create Database
CREATE DATABASE payroll_db;
USE payroll_db;

2️⃣ Create Employee Table
CREATE TABLE employee (
    id INT PRIMARY KEY,
    name VARCHAR(50),
    salary DOUBLE
);

🔧 Configuration

Update database credentials in DBConnection.java:

jdbc:mysql://localhost:3306/payroll_db
username: root
password: your_password

▶️ How to Run

Clone or download the repository

Import the project into IntelliJ / Eclipse / VS Code

Ensure MySQL server is running

Run Main.java

View payroll output in console

🧮 Payroll Logic

Tax Deduction: 10% of basic salary

Allowance: 5% of basic salary

Net Salary Formula:

Net Salary = Basic Salary + Allowance – Tax

📌 Sample Output
Net Salary: 31500.0

💼 Resume Description

Developed a Payroll & HR Management System using Java, JDBC, and MySQL to manage employee records and automate payroll processing with tax and allowance calculations.

🔮 Future Enhancements

Leave Management Module

Swing-based GUI

Role-based login (Admin / Employee)

Salary slip generation (PDF)

Reports & analytics dashboard

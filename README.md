# Database_Management_System_Java

## Overview
This is a Java-based Database Management System that allows users to manage products, orders, customers, payments and suppliers through a graphical interface.
This project was created on 2024/09/25 as a personal project

## Technologies Used
- Java
- MySQL
- JDBC
- Java Swing
- Maven
- Apache Netbeans

## Features
- Add, update, delete records (CRUD)
- Search and filter data
- Export data to PDF
- Multiple database views
- Secure database interaction using PreparedStatement

## Database Structure
The system includes the following tables:
- Products
- Customers
- Suppliers
- Orders
- Payments

(Relationships and constraints are implemented to ensure data integrity.)

## How to Run
1. Install MySQL and create a database
2. Run the SQL scripts in the `database/` folder
3. Update database credentials in the Java code. This is found in the file called 'DB_Connection.java'. Replace the username, password and localhost with your information.
4. Run the application

## What I Learned
- Designing and normalizing relational databases
- Connecting Java applications to databases using JDBC
- Building desktop GUIs with Java Swing
- Implementing CRUD operations and search functionality
- Structuring a full-stack (GUI + DB) application

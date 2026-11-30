CREATE TABLE employees (
    employee_id INT PRIMARY KEY,
    employee_name VARCHAR(100),
    department VARCHAR(50),
    salary DECIMAL(10,2)
);

INSERT INTO employees (employee_id, employee_name, department, salary)
VALUES
(301, 'Meena Krishnan', 'HR', 42000.00),
(302, 'Rahul Kumar', 'IT', 58000.00),
(303, 'Divya Raj', 'Finance', 51000.00);

SELECT * FROM employees;





PROBLEM STATEMENT
A company has an employees table to maintain employee information. The employee_id is the
primary key, and the table stores the employee name, department, and salary.
The company wants to add three new employees to the database.
TABLE STRUCTURE
Table: employees
Constraint Column Data Type
PK employee_id int
— employee_name varchar(100)
— department varchar(50)
— salary decimal(10,2)
TASK
Write SQL statements to insert the following employee records into the employees table.
employee_id employee_name department salary
301 Meena Krishnan HR 42000.00
302 Rahul Kumar IT 58000.00
303 Divya Raj Finance 51000.00

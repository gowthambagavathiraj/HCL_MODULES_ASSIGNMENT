SELECT employees.employee_name, departments.department_name
FROM employees
INNER JOIN departments
ON employees.department_id = departments.department_id;






PROBLEM STATEMENT
A company stores employee and department details in separate tables. Display each employee’s
name along with the department name.
TABLE RECORDS
Table: employees
employee_id employee_name department_id
101 Arun 1
102 Priya 2
103 Karthik 1
104 Meena 3
105 Ravi 2
Table: departments
department_id department_name
1 IT
2 HR
3 Finance
4 Sales
TASK
Write an SQL statement using INNER JOIN to display the employee name and department name.

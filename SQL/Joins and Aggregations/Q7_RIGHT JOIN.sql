SELECT employees.employee_name, departments.department_name
FROM employees
RIGHT JOIN departments
ON employees.department_id = departments.department_id;



PROBLEM STATEMENT
A company wants to display every department along with the employees assigned to it.
Departments without employees should also be displayed.
TABLE RECORDS
Table: employees
employee_id employee_name department_id
701 Anitha 1
702 Bala 2
703 Deepak 1
704 Kavya 3
Table: departments
department_id department_name
1 IT
2 HR
3 Finance

TASK
Write an SQL statement using RIGHT JOIN to display every department and its employees.

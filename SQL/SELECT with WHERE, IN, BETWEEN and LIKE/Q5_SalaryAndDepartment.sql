SELECT employee_name, department, salary
FROM employees
WHERE (department = 'IT' OR department = 'Finance')
AND salary BETWEEN 50000 AND 80000;



PROBLEM STATEMENT
A company wants to identify employees from the IT or Finance departments whose salary is
between ₹50,000 and ₹80,000.
TABLE RECORDS
Table: employees
employee_id employee_name department salary
501 Suresh IT 65000.00
502 Divya HR 70000.00
503 Ganesh Finance 78000.00
504 Priya Sales 55000.00
505 Manoj IT 48000.00
506 Lakshmi Finance 52000.00

TASK
Write an SQL statement to display the employee name, department, and salary of employees who
belong to the IT or Finance department and have a salary between ₹50,000 and ₹80,000.

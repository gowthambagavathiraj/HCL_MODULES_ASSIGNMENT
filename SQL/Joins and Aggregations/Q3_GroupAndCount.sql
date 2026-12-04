SELECT department, COUNT(*) AS employee_count
FROM employees
GROUP BY department;





PROBLEM STATEMENT
A company wants to know the number of employees working in each department.
TABLE RECORDS
Table: employees
employee_id employee_name department
301 Suresh IT
302 Divya IT
303 Ganesh HR
304 Kavya Finance
305 Manoj IT
TASK
Write an SQL statement using GROUP BY and COUNT() to find the number of employees in each
department.

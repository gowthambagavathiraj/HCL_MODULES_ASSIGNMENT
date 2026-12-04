SELECT department, COUNT(*) AS employee_count
FROM employees
GROUP BY department
HAVING COUNT(*) > 2;





Question 39 – GROUP BY, COUNT and HAVING
Level: Medium
PROBLEM STATEMENT
A company wants to identify departments that have more than two employees.
TABLE RECORDS
Table: employees
employee_id employee_name department
401 Arun IT
402 Priya IT
403 Ravi IT
404 Meena HR
405 Karthik Finance
406 Divya HR
TASK
Write an SQL statement using GROUP BY, COUNT() and HAVING to display departments having
more than two employees.

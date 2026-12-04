SELECT department, AVG(salary) AS average_salary
FROM employees
GROUP BY department
HAVING AVG(salary) > 60000;


PROBLEM STATEMENT
A company wants to identify departments whose average employee salary is greater than ₹60,000.
TABLE RECORDS
Table: employees
employee_id employee_name department salary
601 Arun IT 70000.00
602 Priya IT 80000.00
603 Ravi HR 50000.00
604 Meena HR 55000.00
605 Karthik Finance 75000.00
606 Divya Finance 65000.00
TASK
Write an SQL statement using GROUP BY, AVG() and HAVING to display departments whose average
salary is greater than ₹60,000.

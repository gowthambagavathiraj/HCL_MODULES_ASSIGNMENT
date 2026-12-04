UPDATE employees
SET bonus = salary * 0.10
WHERE experience_years BETWEEN 3 AND 6;



PROBLEM STATEMENT
A company is reviewing employee performance. Employees who have completed between 3 and 6
years of experience will receive a bonus equal to 10% of their current salary.

  
TABLE RECORDS
Table: employees
employee_id employee_name department experience_years salary bonus
7001 Hari Prasad Development 2 45000.00 0.00
7002 Nisha Kumar Testing 3 48000.00 0.00
7003 Sanjay Raj Development 5 62000.00 0.00
7004 Lakshmi Devi HR 7 55000.00 0.00
7005 Vignesh Kumar Testing 6 58000.00 0.00
7006 Deepa Sharma Finance 4 52000.00 0.00
7007 Arun Raj Development 8 70000.00 0.00
  

TASK
Write an SQL statement to calculate and update the bonus as 10% of the salary for employees whose
experience is between 3 and 6 years, including both boundary values.



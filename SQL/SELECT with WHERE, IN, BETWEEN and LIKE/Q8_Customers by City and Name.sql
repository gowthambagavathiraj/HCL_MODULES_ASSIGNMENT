SELECT customer_id, customer_name, city
FROM customers
WHERE city IN ('Chennai', 'Coimbatore')
AND customer_name LIKE '%a';









PROBLEM STATEMENT
A delivery company wants to find customers from either Chennai or Coimbatore whose names end
with the letter a.
TABLE RECORDS
Table: customers

SQL Practice Assignment · Page 18 of
customer_id customer_name city total_orders
801 Anitha Chennai 12
802 Priya Coimbatore 8
803 Karthik Chennai 15
804 Meena Madurai 10
805 Divya Coimbatore 7
806 Arun Chennai 9
TASK
Write an SQL statement to display the customer ID, customer name, and city of customers who are
from Chennai or Coimbatore and whose names end with a.

SELECT customers.customer_name, orders.order_id
FROM customers
LEFT JOIN orders
ON customers.customer_id = orders.customer_id;









PROBLEM STATEMENT
An online store wants to display all customers along with their order IDs. Customers who have not
placed any order should also be displayed.

SQL Practice Assignment · Page 27 of

TABLE RECORDS
Table: customers
customer_id customer_name
201 Arun
202 Priya
203 Meena
204 Ravi
Table: orders
order_id customer_id amount
1001 201 2500.00
1002 201 3500.00
1003 202 4200.00
1004 203 1800.00
TASK
Write an SQL statement using LEFT JOIN to display every customer and their order ID.

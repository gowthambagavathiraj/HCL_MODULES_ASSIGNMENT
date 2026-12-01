SELECT order_id, customer_name, total_amount
FROM orders
WHERE order_year = 2025
AND total_amount BETWEEN 2000 AND 10000;









PROBLEM STATEMENT
An online shopping company wants to identify orders placed in 2025 where the order amount was
between ₹2,000 and ₹10,000.

TABLE RECORDS
Table: orders
order_id customer_name order_year total_amount
701 Arun 2025 4500.00
702 Priya 2024 6000.00
703 Karthik 2025 12000.00
704 Meena 2025 8500.00
705 Rahul 2025 1500.00
706 Divya 2025 3000.00

TASK
Write an SQL statement to display the order_id, customer_name, and total_amount of orders
placed in 2025 with an amount between ₹2,000 and ₹10,000.

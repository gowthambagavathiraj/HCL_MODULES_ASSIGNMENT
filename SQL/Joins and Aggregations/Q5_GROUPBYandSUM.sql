SELECT product_name, SUM(amount) AS total_sales
FROM sales
GROUP BY product_name;



PROBLEM STATEMENT
A store records every product sale separately. Find the total sales amount for each product.
TABLE RECORDS
Table: sales
sale_id product_name amount
501 Laptop 50000.00
502 Mouse 1200.00
503 Laptop 55000.00
504 Keyboard 2500.00
505 Mouse 1500.00

TASK
Write an SQL statement using GROUP BY and SUM() to calculate the total sales amount for each
product.

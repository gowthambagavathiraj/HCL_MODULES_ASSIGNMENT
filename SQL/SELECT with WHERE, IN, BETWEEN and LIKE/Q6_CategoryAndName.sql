SELECT product_name, category, price
FROM products
WHERE category IN ('Laptop', 'Mobile')
AND product_name LIKE '%Pro%';










PROBLEM STATEMENT
An electronics store wants to find products from either the Laptop or Mobile category whose
product names contain the word Pro.
TABLE RECORDS
Table: products
product_id product_name category price
601 Laptop Pro 14 Laptop 75000.00
602 Mobile X1 Mobile 28000.00
603 Mobile Pro Max Mobile 65000.00

SQL Practice Assignment · Page 17 of
604 Laptop Basic Laptop 45000.00
605 Tablet Pro Tablet 32000.00
606 Mobile Lite Mobile 18000.00
TASK
Write an SQL statement to display the product name, category, and price of products belonging to
the Laptop or Mobile category whose names contain Pro.

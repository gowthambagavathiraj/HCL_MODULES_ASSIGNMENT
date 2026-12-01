UPDATE orders
SET delivery_charge = 75.00
WHERE total_amount BETWEEN 1000.00 AND 5000.00;





PROBLEM STATEMENT
An online shopping company maintains delivery information in the orders table. Due to a revised
delivery policy, orders with a total amount between 1000.00 and 5000.00 will have a delivery
charge of 75.00.
Orders outside this range should not be modified.
TABLE RECORDS
Table: orders
order_id customer_name total_amount delivery_charge order_status
4001 Arun Kumar 850.00 50.00 Confirmed
4002 Priya Devi 1500.00 50.00 Confirmed
4003 Karthik Raj 3200.00 50.00 Shipped
4004 Meena Sharma 6200.00 0.00 Confirmed
4005 Suresh Kumar 5000.00 50.00 Processing
4006 Divya Raj 750.00 50.00 Confirmed
  
TASK
Write an SQL statement to update the delivery_charge to 75.00 for orders whose total_amount
is between 1000.00 and 5000.00, including both boundary values.

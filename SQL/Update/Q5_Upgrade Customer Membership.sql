UPDATE customers
SET membership = 'Gold',
    discount = 15.00
WHERE total_spent >= 75000.00;





A retail company has introduced a Gold membership for customers who have spent at least
75000.00. Customers who meet this condition should be upgraded from Regular to Gold, and their
discount percentage should be changed to 15.00.

TABLE RECORDS
Table: customers
customer_id customer_name city membership total_spent discount
5001 Ravi Kumar Chennai Regular 92000.00 5.00
5002 Anitha Devi Coimbatore Regular 48000.00 5.00
5003 Suresh Raj Madurai Regular 76000.00 5.00
5004 Priya Sharma Salem Regular 68000.00 5.00
5005 Kavin Kumar Trichy Regular 125000.00 5.00
5006 Meena Raj Erode Regular 75000.00 5.00

TASK
Write an SQL statement to upgrade customers to Gold membership and set their discount to 15.00
when their total_spent is at least 75000.00.


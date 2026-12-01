UPDATE books
SET available_copies = 5
WHERE category IN ('Programming', 'Database');



PROBLEM STATEMENT

SQL Practice Assignment · Page 23 of

A library maintains book records in the books table. Books belonging to the Programming and
Database categories are being returned to the library and are now available for borrowing.

TABLE RECORDS
Table: books
book_id book_title category available_copies shelf_no
6001 Python Basics Programming 0 S101
6002 World History History 3 S205
6003 SQL Fundamentals Database 0 S102
6004 Operating Systems Programming 0 S103
6005 Indian Economy Economics 2 S301
6006 Database Design Database 0 S104
6007 Java Programming Programming 0 S105

TASK
Write an SQL statement to update available_copies to 5 for all books belonging to either the
Programming or Database category.

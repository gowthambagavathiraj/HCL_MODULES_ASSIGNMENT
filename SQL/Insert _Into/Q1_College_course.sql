CREATE TABLE courses (
    course_id INT,
    course_name VARCHAR(100),
    duration_months INT,
    course_fee DECIMAL(10,2)
);


INSERT INTO courses (course_id, course_name, duration_months, course_fee)
VALUES
(101, 'Python Programming', 6, 25000.00),
(102, 'Data Science', 8, 35000.00),
(103, 'Machine Learning', 10, 45000.00);

SELECT * FROM courses;





PROBLEM STATEMENT
A college has a courses table to store course details. The table contains the course ID, course name,
duration in months, and course fee.
The college wants to add the details of three new courses to the table.
TABLE STRUCTURE
Table: courses
Constraint Column Data Type
— course_id int
— course_name varchar(100)
— duration_months int
— course_fee decimal(10,2)
TASK
Write SQL statements to insert the following three courses into the courses table.
course_id course_name duration_months course_fee
101 Python Programming 6 25000.00
102 Data Science 8 35000.00
103 Machine Learning 10 45000.00

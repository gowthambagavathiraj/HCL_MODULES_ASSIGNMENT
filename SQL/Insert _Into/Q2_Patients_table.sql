CREATE TABLE patients (
    patient_id INT ,
    patient_name VARCHAR(100),
    age INT,
    gender VARCHAR(10),
    city VARCHAR(50)
);



INSERT INTO patients (patient_id, patient_name, age, gender, city)
VALUES
(201, 'Arun', 20, 'Male', 'Karur'),
(301, 'Gowtham', 21, 'Male', 'Dindigul'),
(401, 'Harshitha', 22, 'Female', 'Karur');

select * from patients;



PROBLEM STATEMENT
A hospital has a patients table to maintain patient information. The table stores the patient ID,
patient name, age, gender, and city.
The hospital wants to register three new patients in the system.
TABLE STRUCTURE
Table: patients
Constraint Column Data Type
— patient_id int
— patient_name varchar(100)
— age int
— gender varchar(20)
— city varchar(50)

TASK
Write SQL statements to insert the following patient records into the patients table.
patient_id patient_name age gender city
201 Arun Kumar 35 Male Chennai
202 Priya Sharma 29 Female Coimbatore
203 Karthik Raj 42 Male Madurai

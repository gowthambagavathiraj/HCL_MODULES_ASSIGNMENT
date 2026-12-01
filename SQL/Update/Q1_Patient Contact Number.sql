UPDATE patients
SET contact_number = 9876543212
WHERE patient_id = 1003;









PROBLEM STATEMENT
A hospital maintains patient registration details in the patients table. During registration, the
contact number of patient 1003 was entered incorrectly. The hospital has received the correct
contact number and wants to update the record.

TABLE RECORDS
Table: patients
patient_id patient_name age city contact_number
1001 Arun Kumar 35 Chennai 9876543210
1002 Priya Devi 29 Coimbatore 9876543211
1003 Karthik Raj 42 Madurai 9876543200
1004 Meena Sharma 31 Salem 9876543213
1005 Suresh Kumar 48 Trichy 9876543214

TASK
Write an SQL statement to update the contact number of patient 1003 to 9876543212.

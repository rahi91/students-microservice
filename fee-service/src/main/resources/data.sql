INSERT INTO receipts
(student_id, student_name, grade, school_name, transaction_date_time,
 reference_number, payment_method, fee_amount, currency)
VALUES
    ('S1001', 'Sharaf Aboobacker', '3', 'Skiply School of Excellence',
     CURRENT_TIMESTAMP, 'REF-DEMO-0001', 'CARD', 100.00, 'AED');

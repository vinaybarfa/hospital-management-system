-- Patients
INSERT IGNORE INTO patient(name, gender, birth_date, email, blood_group)
VALUES
('Aarav Sharma', 'MALE', '1998-05-10', 'aarav.sharma@example.com', 'O_POSITIVE'),
('Diva Patel', 'FEMALE', '1995-08-20', 'diya.patel@example.com', 'A_POSITIVE'),
('Dishant Verma', 'MALE', '1988-03-15', 'dishant.verma@example.com', 'A_POSITIVE'),
('Neha Iyer', 'FEMALE', '1992-12-18', 'neha.iyer@example.com', 'AB_POSITIVE'),
('Kabir Singh', 'MALE', '1993-07-11', 'kabir.singh@example.com', 'O_POSITIVE');

-- Doctors
INSERT IGNORE INTO doctor (name, specialization, email)
VALUES
('Dr. Rakesh Mehta', 'Cardiology', 'rakesh.mehta@example.com'),
('Dr. Sneha Kapoor', 'Dermatology', 'sneha.kapoor@example.com'),
('Dr. Arjun Nair', 'Orthopedics', 'arjun.nair@example.com');

-- Appointments (safe version)
INSERT INTO appointment (appointment_time, reason, doctor_id, patient_id)
VALUES
(
 '2025-07-01 10:30:00',
 'General Checkup',
 (SELECT id FROM doctor WHERE email='rakesh.mehta@example.com'),
 (SELECT id FROM patient WHERE email='diya.patel@example.com')
);

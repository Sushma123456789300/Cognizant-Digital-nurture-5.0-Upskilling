DROP DATABASE IF EXISTS event_portal;
CREATE DATABASE event_portal;
USE event_portal;
CREATE TABLE Users (
  user_id           INT          PRIMARY KEY AUTO_INCREMENT,
  full_name         VARCHAR(100) NOT NULL,
  email             VARCHAR(100) UNIQUE NOT NULL,
  city              VARCHAR(100) NOT NULL,
  registration_date DATE         NOT NULL
);


INSERT INTO Users (full_name, email, city, registration_date) VALUES
  ('Alice Johnson', 'alice@example.com',   'New York',    '2024-12-01'),
  ('Bob Smith',     'bob@example.com',     'Los Angeles', '2024-12-05'),
  ('Charlie Lee',   'charlie@example.com', 'Chicago',     '2024-12-10'),
  ('Diana King',    'diana@example.com',   'New York',    '2025-01-15'),
  ('Ethan Hunt',    'ethan@example.com',   'Los Angeles', '2025-02-01');

SELECT * FROM Users;
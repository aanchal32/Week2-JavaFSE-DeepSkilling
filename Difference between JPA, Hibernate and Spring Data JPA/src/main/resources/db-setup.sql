CREATE DATABASE IF NOT EXISTS employee_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

CREATE USER IF NOT EXISTS 'jpa_user'@'localhost' IDENTIFIED BY 'your_password';

GRANT ALL PRIVILEGES ON employee_db.* TO 'jpa_user'@'localhost';
FLUSH PRIVILEGES;

USE employee_db;

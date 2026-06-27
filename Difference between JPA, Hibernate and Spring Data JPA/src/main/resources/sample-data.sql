USE employee_db;

INSERT INTO employees (name, email, department, salary, created_at, updated_at) VALUES
('Alice Johnson',    'alice.johnson@example.com',    'Engineering',  95000.00, NOW(), NOW()),
('Bob Smith',        'bob.smith@example.com',        'Marketing',    72000.00, NOW(), NOW()),
('Carol Williams',   'carol.williams@example.com',   'Engineering',  88000.00, NOW(), NOW()),
('David Brown',      'david.brown@example.com',      'HR',           65000.00, NOW(), NOW()),
('Eva Martinez',     'eva.martinez@example.com',     'Finance',      110000.00, NOW(), NOW()),
('Frank Lee',        'frank.lee@example.com',        'Engineering',  92000.00, NOW(), NOW()),
('Grace Chen',       'grace.chen@example.com',       'Marketing',    68000.00, NOW(), NOW()),
('Henry Wilson',     'henry.wilson@example.com',     'Finance',      105000.00, NOW(), NOW()),
('Iris Taylor',      'iris.taylor@example.com',      'HR',           63000.00, NOW(), NOW()),
('Jack Anderson',    'jack.anderson@example.com',    'Engineering',  97000.00, NOW(), NOW());

SELECT id, name, department, salary FROM employees ORDER BY id;

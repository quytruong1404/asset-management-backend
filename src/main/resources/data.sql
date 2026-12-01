-- Du lieu mau cho H2 Database (dong bo voi v2)
INSERT INTO devices (code, name, category, status) VALUES
('TB-001', 'Laptop Dell Latitude 5430', 'Laptop', 'IN_USE'),
('TB-002', 'MacBook Air M2', 'Laptop', 'AVAILABLE'),
('TB-003', 'Man hinh Dell 24 inch', 'Man hinh', 'AVAILABLE'),
('TB-004', 'May in Canon LBP 2900', 'May in', 'MAINTENANCE'),
('TB-005', 'Ban phim co Logitech K845', 'Phu kien', 'AVAILABLE');

INSERT INTO borrow_requests (borrower_name, device_id, borrow_date, return_date, status) VALUES
('Nguyen Van An', 1, '2026-11-20', NULL, 'APPROVED'),
('Tran Thi Binh', 2, '2026-11-25', NULL, 'PENDING'),
('Le Minh Cuong', 3, '2026-11-10', '2026-11-15', 'RETURNED');

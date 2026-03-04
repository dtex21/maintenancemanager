BEGIN;

-- 1. Populate mm.users
INSERT INTO mm.users (username, email, password) VALUES
('admin_user', 'admin@maintenance.com', '$2a$12$X8sZLUHbBpQFxGaNZV/fXuQwfy6QrLcGe3BZVAcuNBRH8rg8mCDzO'),
('john_worker', 'john@maintenance.com', '$2a$12$9x3zNLhEl4a2Xijxu8t3q.pbmYZazvAsMQfTfQl9MCBzTEW8YpAH2'),
('sarah_tech', 'sarah@maintenance.com', '$2a$12$WJnYrZNq23iOBtQyGJUEYu6asBb8RBrAq0bIMtreGglZzTREnJya.'),
('manager_bob', 'bob@maintenance.com', '$2a$12$jwBq3Ds4WiFsiaNTSyRdeOPXVjejpMS/qa5hm.n4/36HmFc1oPEY6'),
('alice_eng', 'alice@maintenance.com', '$2a$12$rIxsGdSj7O5SNWtNrFc8xextjYbWvDYqR9iU8XSmLQcqRMuL3ptFm');

-- 2. Populate mm.roles
INSERT INTO mm.roles (name, display_name, is_essential, description) VALUES
('ADMIN', 'Administrator', true, 'Full system access'),
('WS_ADMIN', 'Workspace Administrator', false, 'Full system access within a workspace'),
('MANAGER', 'Operations Manager', false, 'Manages orders'),
('WORKER', 'Field Technician', false, 'Assigned to work orders'),
('CUSTOMER', 'Customer', false, 'Very limited access');

-- 3. Populate mm.permissions
INSERT INTO mm.permissions (name) VALUES
('create'),
('read'),
('update'),
('delete'),
('upload_files');

-- 4. Populate mm.tenants (Organizations)
INSERT INTO mm.tenants (name) VALUES
('Global Logistics Hub'),
('Metro Housing Authority'),
('Skyline Tech Park'),
('Industrial Park West');

-- 5. Populate mm.customers
INSERT INTO mm.customers (firstname, lastname, mobile, email) VALUES
('Luca', 'Bianchi', '+393471234567', 'l.bianchi@esempio.it'),
('Amélie', 'Dubois', '+33612355678', 'a.dubois@service.fr'),
('Lukas', 'Schmidt', '+4915123456789', 'lukas@schmidt.de'),
('Elena', 'García', '+34612345678', 'elena@museo.es'),
('Sven', 'Johansson', '+46701234567', 'sven@johansson.se');

-- 6. Populate mm.addresses
INSERT INTO mm.addresses (street, "number", city, country) VALUES
('High St', 10, 'Slough', 'UK'),
('Rue de la Paix', 400, 'Paris', 'France'),
('Alexanderplatz', 1, 'Berlin', 'Germany'),
('Via Appia Antica', 50, 'Rome', 'Italy'),
('Paseo de Gracia', 92, 'Barcelona', 'Spain');

-- 7. Populate mm.items (Inventory)
INSERT INTO mm.items (name, category, amount) VALUES
('LED Bulb 60W', 'Electrical', 150.00),
('HVAC Filter', 'Mechanical', 45.00),
('Copper Pipe 2m', 'Plumbing', 30.00),
('Industrial Paint 5L', 'General', 12.00),
('Circuit Breaker 20A', 'Electrical', 25.00);

-- 8. Populate mm.files (Binary data placeholder)
INSERT INTO mm.files (file) VALUES
('\x010203'::bytea),
('\x040506'::bytea),
('\x070809'::bytea),
('\x0A0B0C'::bytea),
('\x0D0E0F'::bytea);

-- Junction/Dependent Tables (Linking the above)

-- 9. mm.user_roles
INSERT INTO mm.user_roles (role_id, user_id)
SELECT r.id, u.id FROM mm.roles r, mm.users u 
WHERE (r.name = 'ADMIN' AND u.username = 'admin_user')
   OR (r.name = 'WORKER' AND u.username = 'john_worker')
   OR (r.name = 'WORKER' AND u.username = 'sarah_tech')
   OR (r.name = 'MANAGER' AND u.username = 'manager_bob')
   OR (r.name = 'WS_ADMIN' AND u.username = 'alice_eng');

-- 10. mm.role_permissions
INSERT INTO mm.role_permissions (role_id, permission_id)
SELECT r.id, p.id FROM mm.roles r, mm.permissions p
WHERE r.name = 'ADMIN'; -- Give Admin everything for this sample

-- 11. mm.tenant_users
INSERT INTO mm.tenant_users (user_id, tenant_id)
SELECT u.id, t.id FROM mm.users u, mm.tenants t 
LIMIT 5;

-- 12. mm.assets
INSERT INTO mm.assets (customer_id, address_id)
SELECT c.id, a.id FROM mm.customers c, mm.addresses a 
WHERE c.firstname = 'Luca' AND a.city = 'Rome' UNION ALL
SELECT c.id, a.id FROM mm.customers c, mm.addresses a 
WHERE c.firstname = 'Amélie' AND a.city = 'Paris' UNION ALL
SELECT c.id, a.id FROM mm.customers c, mm.addresses a 
WHERE c.firstname = 'Lukas' AND a.city = 'Berlin' UNION ALL
SELECT c.id, a.id FROM mm.customers c, mm.addresses a 
WHERE c.firstname = 'Elena' AND a.city = 'Barcelona' UNION ALL
SELECT c.id, a.id FROM mm.customers c, mm.addresses a 
WHERE c.firstname = 'Sven' AND a.city = 'Slough';

-- 13. mm.requests
INSERT INTO mm.requests (asset_id, description)
(SELECT id, 'AC making a weird noise' FROM mm.assets LIMIT 1 OFFSET 0) UNION ALL
(SELECT id, 'Leaky faucet in breakroom' FROM mm.assets LIMIT 1 OFFSET 1) UNION ALL
(SELECT id, 'Flickering lights in garage' FROM mm.assets LIMIT 1 OFFSET 2) UNION ALL
(SELECT id, 'Broken window pane' FROM mm.assets LIMIT 1 OFFSET 3) UNION ALL
(SELECT id, 'Door lock jammed' FROM mm.assets LIMIT 1 OFFSET 4);

-- 14. mm.purchase_orders
INSERT INTO mm.purchase_orders (short_id, supplier, item_id, cost)
SELECT 'a97Etw42', 'Home Depot', id, 200.00 FROM mm.items WHERE name = 'LED Bulb 60W' UNION ALL
SELECT '98fGG65e', 'Grainger', id, 150.00 FROM mm.items WHERE name = 'HVAC Filter' UNION ALL
SELECT 'jghHD74k', 'PipeSupply Co', id, 80.00 FROM mm.items WHERE name = 'Copper Pipe 2m' UNION ALL
SELECT '98nVH65D', 'Sherwin Williams', id, 300.00 FROM mm.items WHERE name = 'Industrial Paint 5L' UNION ALL
SELECT 'Pof97sd6', 'Electric Direct', id, 45.00 FROM mm.items WHERE name = 'Circuit Breaker 20A';

-- 15. mm.work_orders
INSERT INTO mm.work_orders (title, description, asset_id, priority)
(SELECT 'AC Repair', 'Check the compressor unit', id, 1 FROM mm.assets LIMIT 1 OFFSET 0) UNION ALL
(SELECT 'Plumbing Fix', 'Replace copper pipe under sink', id, 2 FROM mm.assets LIMIT 1 OFFSET 1) UNION ALL
(SELECT 'Light Replacement', 'Replace all bulbs in section A', id, 3 FROM mm.assets LIMIT 1 OFFSET 2) UNION ALL
(SELECT 'Window Repair', 'Board up and measure for glass', id, 1 FROM mm.assets LIMIT 1 OFFSET 3) UNION ALL
(SELECT 'Locksmithing', 'Replace front door barrel', id, 1 FROM mm.assets LIMIT 1 OFFSET 4);

-- 16. mm.work_orders_workers
INSERT INTO mm.work_orders_workers (work_order_id, worker_id)
SELECT wo.id, u.id FROM mm.work_orders wo, mm.users u 
WHERE u.username = 'john_worker'
LIMIT 2;

INSERT INTO mm.work_orders_workers (work_order_id, worker_id)
SELECT wo.id, u.id FROM mm.work_orders wo, mm.users u
WHERE u.username = 'sarah_tech'
LIMIT 3 OFFSET 1;

-- 17. mm.work_orders_purchase_order_short_ids
INSERT INTO mm.work_orders_purchase_order_short_ids (work_order_id, purchase_order_short_id)
SELECT wo.id, po.short_id FROM mm.work_orders wo, mm.purchase_orders po 
LIMIT 2;

-- 18. mm.work_orders_files
INSERT INTO mm.work_orders_files (work_order_id, file_id)
SELECT wo.id, f.id FROM mm.work_orders wo, mm.files f 
LIMIT 3;

-- 19. mm.request_files
INSERT INTO mm.request_files (request_id, file_id)
SELECT r.id, f.id FROM mm.requests r, mm.files f 
LIMIT 3;

COMMIT;

BEGIN;

-- =========================================================
-- 1. TENANT ISOLATION INDEXES
-- Every query in a multi-tenant app usually filters by tenant_id.
-- These are crucial for Row Level Security (RLS) performance.
-- =========================================================

CREATE INDEX idx_files_tenant_id ON mm.files(tenant_id);
CREATE INDEX idx_items_tenant_id ON mm.items(tenant_id);
CREATE INDEX idx_purchase_orders_tenant_id ON mm.purchase_orders(tenant_id);
CREATE INDEX idx_requests_tenant_id ON mm.requests(tenant_id);
CREATE INDEX idx_work_orders_tenant_id ON mm.work_orders(tenant_id);
CREATE INDEX idx_tenant_users_tenant_id ON mm.tenant_users(tenant_id);

-- =========================================================
-- 2. FOREIGN KEY & RELATIONSHIP INDEXES
-- Speeds up JOINs between related tables.
-- =========================================================

-- Work Order relationships
CREATE INDEX idx_work_orders_asset_id ON mm.work_orders(asset_id);
CREATE INDEX idx_requests_asset_id ON mm.requests(asset_id);

-- Junction Tables
CREATE INDEX idx_user_roles_user_id ON mm.user_roles(user_id);
CREATE INDEX idx_user_roles_role_id ON mm.user_roles(role_id);

CREATE INDEX idx_work_orders_workers_wo_id ON mm.work_orders_workers(work_order_id);
CREATE INDEX idx_work_orders_workers_worker_id ON mm.work_orders_workers(worker_id);

-- Inventory & Purchasing
CREATE INDEX idx_purchase_orders_item_id ON mm.purchase_orders(item_id);

-- =========================================================
-- 3. SEARCH & LOOKUP INDEXES
-- Speeds up login, customer lookups, and filtering by status/category.
-- =========================================================

-- Unique constraints already create indexes for Primary Keys,
-- but we need them for high-traffic lookups.
CREATE INDEX idx_users_username_lower ON mm.users (LOWER(username));
CREATE INDEX idx_users_email_lower ON mm.users (LOWER(email));

-- Customer lookups
CREATE INDEX idx_customers_email ON mm.customers(email);
CREATE INDEX idx_customers_lastname_firstname ON mm.customers(lastname, firstname);

-- Inventory categorization
CREATE INDEX idx_items_category ON mm.items(category);

COMMIT;

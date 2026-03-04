BEGIN;

-- 1. ADD COLUMNS AND CONSTRAINTS (Initially Nullable)
ALTER TABLE mm.files ADD COLUMN tenant_id uuid;
ALTER TABLE mm.items ADD COLUMN tenant_id uuid;
ALTER TABLE mm.purchase_orders ADD COLUMN tenant_id uuid;
ALTER TABLE mm.requests ADD COLUMN tenant_id uuid;
ALTER TABLE mm.work_orders ADD COLUMN tenant_id uuid;

-- Add Foreign Key Constraints
ALTER TABLE mm.files ADD CONSTRAINT fk_files_tenant FOREIGN KEY (tenant_id) REFERENCES mm.tenants(id) ON DELETE CASCADE;
ALTER TABLE mm.items ADD CONSTRAINT fk_items_tenant FOREIGN KEY (tenant_id) REFERENCES mm.tenants(id) ON DELETE CASCADE;
ALTER TABLE mm.purchase_orders ADD CONSTRAINT fk_purchase_orders_tenant FOREIGN KEY (tenant_id) REFERENCES mm.tenants(id) ON DELETE CASCADE;
ALTER TABLE mm.requests ADD CONSTRAINT fk_requests_tenant FOREIGN KEY (tenant_id) REFERENCES mm.tenants(id) ON DELETE CASCADE;
ALTER TABLE mm.work_orders ADD CONSTRAINT fk_work_orders_tenant FOREIGN KEY (tenant_id) REFERENCES mm.tenants(id) ON DELETE CASCADE;

-- 2. POPULATE DATA
DO $$
DECLARE
    t_metro uuid := (SELECT id FROM mm.tenants WHERE name = 'Metro Housing Authority');
    t_skyline uuid := (SELECT id FROM mm.tenants WHERE name = 'Skyline Tech Park');
    t_global uuid := (SELECT id FROM mm.tenants WHERE name = 'Global Logistics Hub');
    t_industrial uuid := (SELECT id FROM mm.tenants WHERE name = 'Industrial Park West');
BEGIN
    -- Validation: Ensure all IDs were found before proceeding
    IF t_metro IS NULL OR t_skyline IS NULL OR t_global IS NULL OR t_industrial IS NULL THEN
        RAISE EXCEPTION 'One or more tenant names could not be found in mm.tenants';
    END IF;

    -- Update mm.files
    WITH ranked AS (SELECT id, row_number() OVER (ORDER BY id) as rn FROM mm.files)
    UPDATE mm.files f SET tenant_id = CASE
        WHEN r.rn = 1 THEN t_metro
        WHEN r.rn = 2 THEN t_skyline
        WHEN r.rn = 3 THEN t_global
        WHEN r.rn = 4 THEN t_global
        WHEN r.rn = 5 THEN t_industrial END
    FROM ranked r WHERE f.id = r.id;

    -- Update mm.items
    WITH ranked AS (SELECT id, row_number() OVER (ORDER BY id) as rn FROM mm.items)
    UPDATE mm.items i SET tenant_id = CASE
        WHEN r.rn = 1 THEN t_metro
        WHEN r.rn = 2 THEN t_skyline
        WHEN r.rn = 3 THEN t_global
        WHEN r.rn = 4 THEN t_global
        WHEN r.rn = 5 THEN t_industrial END
    FROM ranked r WHERE i.id = r.id;

    -- Update mm.purchase_orders
    WITH ranked AS (SELECT id, row_number() OVER (ORDER BY id) as rn FROM mm.purchase_orders)
    UPDATE mm.purchase_orders po SET tenant_id = CASE
        WHEN r.rn = 1 THEN t_metro
        WHEN r.rn = 2 THEN t_skyline
        WHEN r.rn = 3 THEN t_global
        WHEN r.rn = 4 THEN t_global
        WHEN r.rn = 5 THEN t_industrial END
    FROM ranked r WHERE po.id = r.id;

    -- Update mm.requests
    WITH ranked AS (SELECT id, row_number() OVER (ORDER BY id) as rn FROM mm.requests)
    UPDATE mm.requests req SET tenant_id = CASE
        WHEN r.rn = 1 THEN t_metro
        WHEN r.rn = 2 THEN t_skyline
        WHEN r.rn = 3 THEN t_global
        WHEN r.rn = 4 THEN t_global
        WHEN r.rn = 5 THEN t_industrial END
    FROM ranked r WHERE req.id = r.id;

    -- Update mm.work_orders
    WITH ranked AS (SELECT id, row_number() OVER (ORDER BY id) as rn FROM mm.work_orders)
    UPDATE mm.work_orders wo SET tenant_id = CASE
        WHEN r.rn = 1 THEN t_metro
        WHEN r.rn = 2 THEN t_skyline
        WHEN r.rn = 3 THEN t_global
        WHEN r.rn = 4 THEN t_global
        WHEN r.rn = 5 THEN t_industrial END
    FROM ranked r WHERE wo.id = r.id;
END $$;

-- 3. ENFORCE NOT NULL
ALTER TABLE mm.files ALTER COLUMN tenant_id SET NOT NULL;
ALTER TABLE mm.items ALTER COLUMN tenant_id SET NOT NULL;
ALTER TABLE mm.purchase_orders ALTER COLUMN tenant_id SET NOT NULL;
ALTER TABLE mm.requests ALTER COLUMN tenant_id SET NOT NULL;
ALTER TABLE mm.work_orders ALTER COLUMN tenant_id SET NOT NULL;

COMMIT;

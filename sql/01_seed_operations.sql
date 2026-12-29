-- =====================================================================
-- 01_seed_operations.sql
-- Seeds the master list of operations (permissions) into the operations table.
-- Safe to re-run: operations that already exist (by operation_name) are skipped.
-- =====================================================================
INSERT INTO operations (sys_id, operation_id, operation_name, operation_type, created_at, updated_at, created_by, updated_by)
SELECT gen_random_uuid(),
       'OPERATION-' || LPAD(v.seq::text, 4, '0'),
       v.name,
       -- operation_type is stored as the OperationType enum ordinal (Hibernate default, smallint 0-11)
       array_position(ARRAY['SYSTEM','PROCUREMENT','INVENTORY','WAREHOUSE','SUPPLIER','SALES','FINANCE',
                             'LOGISTICS','INTERNAL_COMPANY','EMPLOYEE_MANAGEMENT','REPORTING','INTEGRATION'], v.type) - 1,
       NOW() AT TIME ZONE 'UTC', NOW() AT TIME ZONE 'UTC', 'SYSTEM', 'SYSTEM'
FROM (
SELECT t.name, t.type, ROW_NUMBER() OVER () AS seq
FROM (VALUES
  -- Employee management
  ('INVITE_EMPLOYEE',          'EMPLOYEE_MANAGEMENT'),
  ('VIEW_EMPLOYEE',            'EMPLOYEE_MANAGEMENT'),
  ('UPDATE_EMPLOYEE',          'EMPLOYEE_MANAGEMENT'),
  ('DEACTIVATE_EMPLOYEE',      'EMPLOYEE_MANAGEMENT'),
  ('DELETE_EMPLOYEE',          'EMPLOYEE_MANAGEMENT'),
  ('ASSIGN_ROLE',              'EMPLOYEE_MANAGEMENT'),
  ('REVOKE_ROLE',              'EMPLOYEE_MANAGEMENT'),

  -- Role management
  ('CREATE_ROLE',              'SYSTEM'),
  ('VIEW_ROLE',                'SYSTEM'),
  ('UPDATE_ROLE',              'SYSTEM'),
  ('DELETE_ROLE',              'SYSTEM'),

  -- Operation management
  ('CREATE_OPERATION',         'SYSTEM'),
  ('VIEW_OPERATION',           'SYSTEM'),
  ('UPDATE_OPERATION',         'SYSTEM'),
  ('DELETE_OPERATION',         'SYSTEM'),

  -- Company profile
  ('VIEW_COMPANY_PROFILE',     'INTERNAL_COMPANY'),
  ('UPDATE_COMPANY_PROFILE',   'INTERNAL_COMPANY'),

  -- Supplier management
  ('VIEW_SUPPLIER',            'SUPPLIER'),
  ('UPDATE_SUPPLIER',          'SUPPLIER'),
  ('APPROVE_SUPPLIER',         'SUPPLIER'),
  ('REJECT_SUPPLIER',          'SUPPLIER'),
  ('SUSPEND_SUPPLIER',         'SUPPLIER'),

  -- Purchase requests
  ('CREATE_PURCHASE_REQUEST',  'PROCUREMENT'),
  ('VIEW_PURCHASE_REQUEST',    'PROCUREMENT'),
  ('UPDATE_PURCHASE_REQUEST',  'PROCUREMENT'),
  ('CANCEL_PURCHASE_REQUEST',  'PROCUREMENT'),
  ('APPROVE_PURCHASE_REQUEST', 'PROCUREMENT'),
  ('REJECT_PURCHASE_REQUEST',  'PROCUREMENT'),

  -- Purchase orders
  ('CREATE_PURCHASE_ORDER',    'PROCUREMENT'),
  ('VIEW_PURCHASE_ORDER',      'PROCUREMENT'),
  ('UPDATE_PURCHASE_ORDER',    'PROCUREMENT'),
  ('CANCEL_PURCHASE_ORDER',    'PROCUREMENT'),
  ('ACCEPT_PURCHASE_ORDER',    'PROCUREMENT'),
  ('REJECT_PURCHASE_ORDER',    'PROCUREMENT'),
  ('SHIP_PURCHASE_ORDER',      'LOGISTICS'),

  -- Warehouses
  ('CREATE_WAREHOUSE',         'WAREHOUSE'),
  ('VIEW_WAREHOUSE',           'WAREHOUSE'),
  ('UPDATE_WAREHOUSE',         'WAREHOUSE'),
  ('DELETE_WAREHOUSE',         'WAREHOUSE'),

  -- Products and inventory
  ('CREATE_PRODUCT',           'INVENTORY'),
  ('VIEW_PRODUCT',             'INVENTORY'),
  ('UPDATE_PRODUCT',           'INVENTORY'),
  ('DELETE_PRODUCT',           'INVENTORY'),
  ('VIEW_INVENTORY',           'INVENTORY'),
  ('ADJUST_INVENTORY',         'INVENTORY'),
  ('TRANSFER_INVENTORY',       'INVENTORY'),
  ('RECEIVE_GOODS',            'WAREHOUSE'),
  ('VIEW_GOODS_RECEIPT',       'WAREHOUSE'),

  -- Invoices
  ('CREATE_INVOICE',           'FINANCE'),
  ('VIEW_INVOICE',             'FINANCE'),
  ('APPROVE_INVOICE',          'FINANCE'),
  ('REJECT_INVOICE',           'FINANCE'),

  -- Reports and audit
  ('VIEW_REPORTS',             'REPORTING'),
  ('VIEW_ACTIVITY_LOG',        'REPORTING')
) AS t(name, type)
) AS v
WHERE NOT EXISTS (
  SELECT 1 FROM operations o WHERE o.operation_name = v.name
);

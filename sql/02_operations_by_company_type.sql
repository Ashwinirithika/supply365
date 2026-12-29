-- =====================================================================
-- 02_operations_by_company_type.sql
-- Fetch the admin operations for each company type.
--
-- Company types (see OperationService.fetchAdminOperationsByCompanyType):
--   INTERNAL_COMPANY    - runs the warehouses: manages suppliers, warehouses,
--                         products, inventory and goods receipts
--   PROCUREMENT_COMPANY - buys goods: raises purchase requests / orders and
--                         approves supplier invoices
--   SUPPLIER_COMPANY    - sells goods: manages its catalog, fulfils purchase
--                         orders and raises invoices
--
-- Every company admin also gets the common admin operations:
-- employee + role management, company profile, reports and activity log.
--
-- Each query returns operation_type_name, which decodes the operation_type
-- smallint (OperationType enum ordinal) into its enum name.
-- Run 01_seed_operations.sql first.
-- =====================================================================


-- ---------------------------------------------------------------------
-- 1. INTERNAL_COMPANY admin operations (expected: 40 rows)
-- ---------------------------------------------------------------------
SELECT o.operation_id,
       o.operation_name,
       (ARRAY['SYSTEM','PROCUREMENT','INVENTORY','WAREHOUSE','SUPPLIER','SALES','FINANCE',
              'LOGISTICS','INTERNAL_COMPANY','EMPLOYEE_MANAGEMENT','REPORTING','INTEGRATION'])[o.operation_type + 1]
           AS operation_type_name
FROM operations o
WHERE o.operation_name IN (
    -- Common admin operations
    'INVITE_EMPLOYEE', 'VIEW_EMPLOYEE', 'UPDATE_EMPLOYEE', 'DEACTIVATE_EMPLOYEE', 'DELETE_EMPLOYEE',
    'ASSIGN_ROLE', 'REVOKE_ROLE',
    'CREATE_ROLE', 'VIEW_ROLE', 'UPDATE_ROLE', 'DELETE_ROLE',
    'VIEW_OPERATION',
    'VIEW_COMPANY_PROFILE', 'UPDATE_COMPANY_PROFILE',
    'VIEW_REPORTS', 'VIEW_ACTIVITY_LOG',
    -- Operation management (platform owner only)
    'CREATE_OPERATION', 'UPDATE_OPERATION', 'DELETE_OPERATION',
    -- Supplier management
    'VIEW_SUPPLIER', 'UPDATE_SUPPLIER', 'APPROVE_SUPPLIER', 'REJECT_SUPPLIER', 'SUSPEND_SUPPLIER',
    -- Procurement visibility
    'VIEW_PURCHASE_REQUEST', 'VIEW_PURCHASE_ORDER',
    -- Warehouses
    'CREATE_WAREHOUSE', 'VIEW_WAREHOUSE', 'UPDATE_WAREHOUSE', 'DELETE_WAREHOUSE',
    -- Products and inventory
    'CREATE_PRODUCT', 'VIEW_PRODUCT', 'UPDATE_PRODUCT', 'DELETE_PRODUCT',
    'VIEW_INVENTORY', 'ADJUST_INVENTORY', 'TRANSFER_INVENTORY',
    'RECEIVE_GOODS', 'VIEW_GOODS_RECEIPT',
    -- Invoices
    'VIEW_INVOICE'
)
ORDER BY o.operation_type, o.operation_name;


-- ---------------------------------------------------------------------
-- 2. PROCUREMENT_COMPANY admin operations (expected: 34 rows)
-- ---------------------------------------------------------------------
SELECT o.operation_id,
       o.operation_name,
       (ARRAY['SYSTEM','PROCUREMENT','INVENTORY','WAREHOUSE','SUPPLIER','SALES','FINANCE',
              'LOGISTICS','INTERNAL_COMPANY','EMPLOYEE_MANAGEMENT','REPORTING','INTEGRATION'])[o.operation_type + 1]
           AS operation_type_name
FROM operations o
WHERE o.operation_name IN (
    -- Common admin operations
    'INVITE_EMPLOYEE', 'VIEW_EMPLOYEE', 'UPDATE_EMPLOYEE', 'DEACTIVATE_EMPLOYEE', 'DELETE_EMPLOYEE',
    'ASSIGN_ROLE', 'REVOKE_ROLE',
    'CREATE_ROLE', 'VIEW_ROLE', 'UPDATE_ROLE', 'DELETE_ROLE',
    'VIEW_OPERATION',
    'VIEW_COMPANY_PROFILE', 'UPDATE_COMPANY_PROFILE',
    'VIEW_REPORTS', 'VIEW_ACTIVITY_LOG',
    -- Supplier visibility
    'VIEW_SUPPLIER',
    -- Purchase requests
    'CREATE_PURCHASE_REQUEST', 'VIEW_PURCHASE_REQUEST', 'UPDATE_PURCHASE_REQUEST',
    'CANCEL_PURCHASE_REQUEST', 'APPROVE_PURCHASE_REQUEST', 'REJECT_PURCHASE_REQUEST',
    -- Purchase orders
    'CREATE_PURCHASE_ORDER', 'VIEW_PURCHASE_ORDER', 'UPDATE_PURCHASE_ORDER', 'CANCEL_PURCHASE_ORDER',
    -- Warehouse, product and inventory visibility
    'VIEW_WAREHOUSE', 'VIEW_PRODUCT', 'VIEW_INVENTORY', 'VIEW_GOODS_RECEIPT',
    -- Invoices
    'VIEW_INVOICE', 'APPROVE_INVOICE', 'REJECT_INVOICE'
)
ORDER BY o.operation_type, o.operation_name;


-- ---------------------------------------------------------------------
-- 3. SUPPLIER_COMPANY admin operations (expected: 27 rows)
-- ---------------------------------------------------------------------
SELECT o.operation_id,
       o.operation_name,
       (ARRAY['SYSTEM','PROCUREMENT','INVENTORY','WAREHOUSE','SUPPLIER','SALES','FINANCE',
              'LOGISTICS','INTERNAL_COMPANY','EMPLOYEE_MANAGEMENT','REPORTING','INTEGRATION'])[o.operation_type + 1]
           AS operation_type_name
FROM operations o
WHERE o.operation_name IN (
    -- Common admin operations
    'INVITE_EMPLOYEE', 'VIEW_EMPLOYEE', 'UPDATE_EMPLOYEE', 'DEACTIVATE_EMPLOYEE', 'DELETE_EMPLOYEE',
    'ASSIGN_ROLE', 'REVOKE_ROLE',
    'CREATE_ROLE', 'VIEW_ROLE', 'UPDATE_ROLE', 'DELETE_ROLE',
    'VIEW_OPERATION',
    'VIEW_COMPANY_PROFILE', 'UPDATE_COMPANY_PROFILE',
    'VIEW_REPORTS', 'VIEW_ACTIVITY_LOG',
    -- Purchase order fulfilment
    'VIEW_PURCHASE_ORDER', 'ACCEPT_PURCHASE_ORDER', 'REJECT_PURCHASE_ORDER', 'SHIP_PURCHASE_ORDER',
    -- Product catalog
    'CREATE_PRODUCT', 'VIEW_PRODUCT', 'UPDATE_PRODUCT', 'DELETE_PRODUCT',
    -- Goods receipts and invoices
    'VIEW_GOODS_RECEIPT',
    'CREATE_INVOICE', 'VIEW_INVOICE'
)
ORDER BY o.operation_type, o.operation_name;

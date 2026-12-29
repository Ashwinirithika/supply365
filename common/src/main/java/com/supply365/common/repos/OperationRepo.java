package com.supply365.common.repos;

import com.supply365.common.models.Operation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface OperationRepo extends JpaRepository<Operation, UUID> {

    // Operation lists mirror sql/02_operations_by_company_type.sql - keep both in sync.

    /**
     * INTERNAL_COMPANY admin operations (40): common admin operations, operation management,
     * supplier management, warehouses, products, inventory, goods receipts and invoice visibility.
     */
    @Query(value = """
            SELECT o.*
            FROM operations o
            WHERE o.operation_name IN (
                'INVITE_EMPLOYEE', 'VIEW_EMPLOYEE', 'UPDATE_EMPLOYEE', 'DEACTIVATE_EMPLOYEE', 'DELETE_EMPLOYEE',
                'ASSIGN_ROLE', 'REVOKE_ROLE', 'CREATE_ROLE', 'VIEW_ROLE', 'UPDATE_ROLE', 'DELETE_ROLE',
                'VIEW_OPERATION', 'VIEW_COMPANY_PROFILE', 'UPDATE_COMPANY_PROFILE', 'VIEW_REPORTS', 'VIEW_ACTIVITY_LOG',
                'CREATE_OPERATION', 'UPDATE_OPERATION', 'DELETE_OPERATION',
                'VIEW_SUPPLIER', 'UPDATE_SUPPLIER', 'APPROVE_SUPPLIER', 'REJECT_SUPPLIER', 'SUSPEND_SUPPLIER',
                'VIEW_PURCHASE_REQUEST', 'VIEW_PURCHASE_ORDER',
                'CREATE_WAREHOUSE', 'VIEW_WAREHOUSE', 'UPDATE_WAREHOUSE', 'DELETE_WAREHOUSE',
                'CREATE_PRODUCT', 'VIEW_PRODUCT', 'UPDATE_PRODUCT', 'DELETE_PRODUCT',
                'VIEW_INVENTORY', 'ADJUST_INVENTORY', 'TRANSFER_INVENTORY',
                'RECEIVE_GOODS', 'VIEW_GOODS_RECEIPT',
                'VIEW_INVOICE'
            )
            ORDER BY o.operation_type, o.operation_name
            """, nativeQuery = true)
    public List<Operation> fetchInternalAdminOperations();

    /**
     * PROCUREMENT_COMPANY admin operations (34): common admin operations, purchase requests,
     * purchase orders, invoice approval and read-only supplier/warehouse/product/inventory access.
     */
    @Query(value = """
            SELECT o.*
            FROM operations o
            WHERE o.operation_name IN (
                'INVITE_EMPLOYEE', 'VIEW_EMPLOYEE', 'UPDATE_EMPLOYEE', 'DEACTIVATE_EMPLOYEE', 'DELETE_EMPLOYEE',
                'ASSIGN_ROLE', 'REVOKE_ROLE', 'CREATE_ROLE', 'VIEW_ROLE', 'UPDATE_ROLE', 'DELETE_ROLE',
                'VIEW_OPERATION', 'VIEW_COMPANY_PROFILE', 'UPDATE_COMPANY_PROFILE', 'VIEW_REPORTS', 'VIEW_ACTIVITY_LOG',
                'VIEW_SUPPLIER',
                'CREATE_PURCHASE_REQUEST', 'VIEW_PURCHASE_REQUEST', 'UPDATE_PURCHASE_REQUEST',
                'CANCEL_PURCHASE_REQUEST', 'APPROVE_PURCHASE_REQUEST', 'REJECT_PURCHASE_REQUEST',
                'CREATE_PURCHASE_ORDER', 'VIEW_PURCHASE_ORDER', 'UPDATE_PURCHASE_ORDER', 'CANCEL_PURCHASE_ORDER',
                'VIEW_WAREHOUSE', 'VIEW_PRODUCT', 'VIEW_INVENTORY', 'VIEW_GOODS_RECEIPT',
                'VIEW_INVOICE', 'APPROVE_INVOICE', 'REJECT_INVOICE'
            )
            ORDER BY o.operation_type, o.operation_name
            """, nativeQuery = true)
    public List<Operation> fetchProcurementAdminOperations();

    /**
     * SUPPLIER_COMPANY admin operations (27): common admin operations, purchase order fulfilment,
     * product catalog, goods receipt visibility and invoicing.
     */
    @Query(value = """
            SELECT o.*
            FROM operations o
            WHERE o.operation_name IN (
                'INVITE_EMPLOYEE', 'VIEW_EMPLOYEE', 'UPDATE_EMPLOYEE', 'DEACTIVATE_EMPLOYEE', 'DELETE_EMPLOYEE',
                'ASSIGN_ROLE', 'REVOKE_ROLE', 'CREATE_ROLE', 'VIEW_ROLE', 'UPDATE_ROLE', 'DELETE_ROLE',
                'VIEW_OPERATION', 'VIEW_COMPANY_PROFILE', 'UPDATE_COMPANY_PROFILE', 'VIEW_REPORTS', 'VIEW_ACTIVITY_LOG',
                'VIEW_PURCHASE_ORDER', 'ACCEPT_PURCHASE_ORDER', 'REJECT_PURCHASE_ORDER', 'SHIP_PURCHASE_ORDER',
                'CREATE_PRODUCT', 'VIEW_PRODUCT', 'UPDATE_PRODUCT', 'DELETE_PRODUCT',
                'VIEW_GOODS_RECEIPT', 'CREATE_INVOICE', 'VIEW_INVOICE'
            )
            ORDER BY o.operation_type, o.operation_name
            """, nativeQuery = true)
    public List<Operation> fetchSupplierAdminOperations();
}



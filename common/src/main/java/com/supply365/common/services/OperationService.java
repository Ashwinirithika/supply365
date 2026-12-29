package com.supply365.common.services;

import com.supply365.common.models.Operation;
import com.supply365.common.repos.OperationRepo;

import java.util.List;

public class OperationService {
    private OperationRepo operationRepo;

    public OperationService(OperationRepo operationRepo){
        this.operationRepo = operationRepo;
    }

    public List<Operation> fetchAdminOperationsByCompanyType(String companyType){
        return switch (companyType) {
            case "INTERNAL_COMPANY" -> operationRepo.fetchInternalAdminOperations();
            case "PROCUREMENT_COMPANY" -> operationRepo.fetchProcurementAdminOperations();
            case "SUPPLIER_COMPANY" -> operationRepo.fetchSupplierAdminOperations();
            default -> throw new IllegalArgumentException("Incorrect companyType passed");
        };
    }

}

package com.supply365.wims.transformers;

import com.supply365.common.models.Employee;
import com.supply365.common.models.Role;
import com.supply365.common.models.SupplierCompany;
import com.supply365.common.utilities.SystemUtility;
import com.supply365.wims.dtos.requests.SupplierCompanyRegistrationRequest;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;

public class SystemTransformer {
    /**
     * Work of this function is to map SupplierCompanyRegistrationDto -> SupplierCompany
     *
     */
    public static SupplierCompany transformRegistrationDtoToSupplierCompany(
        SupplierCompanyRegistrationRequest supplierCompanyRegistrationRequest
                )
     {
        SupplierCompany supplierCompany = new SupplierCompany();
        supplierCompany.setSupplierCategory(supplierCompanyRegistrationRequest.getSupplierCategory());
        supplierCompany.setSupplierType(supplierCompanyRegistrationRequest.getSupplierType());
        supplierCompany.setPaymentTerms(supplierCompanyRegistrationRequest.getPaymentTerms());
        supplierCompany.setOnboardingStatus("PENDING");
        supplierCompany.setContractStartDate(supplierCompanyRegistrationRequest.getContractStartDate());
        supplierCompany.setContractEndDate(supplierCompanyRegistrationRequest.getContractEndDate());
        supplierCompany.setRating(3.0);
        supplierCompany.setLeadTimeInDays(supplierCompanyRegistrationRequest.getLeadTimeInDays());
        supplierCompany.setMinimumOrderValue(supplierCompanyRegistrationRequest.getMinimumOrderValue());

        //company model fields
        supplierCompany.setCompanyId(SystemUtility.generateId("SUPPLIER-COMPANY"));
        supplierCompany.setCompanyName(supplierCompanyRegistrationRequest.getCompanyName());
        supplierCompany.setLegalName(supplierCompanyRegistrationRequest.getLegalName());
        supplierCompany.setCompanyEmail(supplierCompanyRegistrationRequest.getCompanyEmail());
        supplierCompany.setContactNumber(supplierCompanyRegistrationRequest.getContactNumber());
        supplierCompany.setWebsite(supplierCompanyRegistrationRequest.getWebsite());
        supplierCompany.setAddress(supplierCompanyRegistrationRequest.getAddress());
        supplierCompany.setLogoImageLink("");
        supplierCompany.setTaxIdentificationNumber(supplierCompanyRegistrationRequest.getTaxIdentificationNumber());
        supplierCompany.setRegistrationNumber(supplierCompanyRegistrationRequest.getRegistrationNumber());
        supplierCompany.setCountry(supplierCompanyRegistrationRequest.getCountry());
        supplierCompany.setStatus("PENDING");
        supplierCompany.setDescription(supplierCompanyRegistrationRequest.getDescription());
        //Record model fields
         supplierCompany.setCreatedAt(LocalDateTime.now(ZoneOffset.UTC));
         supplierCompany.setActivities(new ArrayList<>());
         supplierCompany.setUpdatedAt(LocalDateTime.now(ZoneOffset.UTC));
         supplierCompany.setCreatedBy("SYSTEM");
         supplierCompany.setUpdatedBy("SYSTEM");

         return supplierCompany;

    }

    /**
     * Work for this function map supplier company details to admin employee -> becuase this auto created account.
     * @param supplierCompany
     * @return
     */
    public static Employee transformCompanyToAdminEmployee(SupplierCompany supplierCompany,
                                                           Role role){
        Employee employee = new Employee();
        employee.setEmployeeId(SystemUtility.generateId("EMPLOYEE"));
        employee.setDesignation("System Administrator");
        employee.setSupplierCompany(supplierCompany);
        employee.setRoles(List.of(role));
        employee.setJoiningDate(LocalDate.now(ZoneOffset.UTC));
        employee.setUserId(SystemUtility.generateId("USER"));
        employee.setWorkEmail(supplierCompany.getCompanyEmail());
        employee.setPersonalEmail(supplierCompany.getCompanyEmail());
        employee.setPassword(SystemUtility.generateRandomPassword(10));
        employee.setPhoneNumber(supplierCompany.getContactNumber());
        employee.setAddress(supplierCompany.getAddress());
        employee.setCreatedAt(LocalDateTime.now(ZoneOffset.UTC));
        employee.setUpdatedAt(LocalDateTime.now(ZoneOffset.UTC));
        employee.setCreatedBy("SYSTEM");
        employee.setUpdatedBy("SYSTEM");
        employee.setActivities(new ArrayList<>());
        return employee;
    }



}



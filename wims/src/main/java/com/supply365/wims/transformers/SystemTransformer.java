package com.supply365.wims.transformers;

import com.supply365.common.models.SupplierCompany;
import com.supply365.common.utilities.SystemUtility;
import com.supply365.wims.dtos.requests.SupplierCompanyRegistrationRequest;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;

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


    }



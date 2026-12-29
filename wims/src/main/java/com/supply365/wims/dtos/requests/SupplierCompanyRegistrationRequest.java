package com.supply365.wims.dtos.requests;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SupplierCompanyRegistrationRequest {
    private String supplierCategory;
    private String supplierType;
    private String paymentTerms;
    private String paymentMethod;
    private String contractStartDate;
    private String contractEndDate;
    private Integer leadTimeInDays;
    private double minimumOrderValue;
    private String companyName;
    private String legalName;
    private String companyEmail;
    private String contactNumber;
    private String website;
    private String address;
    private String taxIdentificationNumber;
    private String registrationNumber;
    private String country;
    private String currency;
    private String status;
    private String description;

}

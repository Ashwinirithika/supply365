package com.supply365.common.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;



@Table(name = "supplier-companies")
@Entity
public class SupplierCompany extends Company{
    private String supplierCategory;
    private String supplierType;
    private String paymentTerms;
    private String paymentMethod;
    private String onboardingStatus;
    private String contractStartDate;
    private String contractEndDate;
    private double rating;
    private Integer leadTimeInDays;
    private double minimumOrderValue;

    // Default constructor
    public SupplierCompany() {
        super();
    }

    // Parameterized constructor
    public SupplierCompany(
            String supplierCategory,
            String supplierType,
            String paymentTerms,
            String paymentMethod,
            String onboardingStatus,
            String contractStartDate,
            String contractEndDate,
            double rating,
            Integer leadTimeInDays,
            double minimumOrderValue) {

        super();

        this.supplierCategory = supplierCategory;
        this.supplierType = supplierType;
        this.paymentTerms = paymentTerms;
        this.paymentMethod = paymentMethod;
        this.onboardingStatus = onboardingStatus;
        this.contractStartDate = contractStartDate;
        this.contractEndDate = contractEndDate;
        this.rating = rating;
        this.leadTimeInDays = leadTimeInDays;
        this.minimumOrderValue = minimumOrderValue;
    }

    // Getters and Setters

    public String getSupplierCategory() {
        return supplierCategory;
    }

    public void setSupplierCategory(String supplierCategory) {
        this.supplierCategory = supplierCategory;
    }

    public String getSupplierType() {
        return supplierType;
    }

    public void setSupplierType(String supplierType) {
        this.supplierType = supplierType;
    }

    public String getPaymentTerms() {
        return paymentTerms;
    }

    public void setPaymentTerms(String paymentTerms) {
        this.paymentTerms = paymentTerms;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getOnboardingStatus() {
        return onboardingStatus;
    }

    public void setOnboardingStatus(String onboardingStatus) {
        this.onboardingStatus = onboardingStatus;
    }

    public String getContractStartDate() {
        return contractStartDate;
    }

    public void setContractStartDate(String contractStartDate) {
        this.contractStartDate = contractStartDate;
    }

    public String getContractEndDate() {
        return contractEndDate;
    }

    public void setContractEndDate(String contractEndDate) {
        this.contractEndDate = contractEndDate;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public Integer getLeadTimeInDays() {
        return leadTimeInDays;
    }

    public void setLeadTimeInDays(Integer leadTimeInDays) {
        this.leadTimeInDays = leadTimeInDays;
    }

    public double getMinimumOrderValue() {
        return minimumOrderValue;
    }

    public void setMinimumOrderValue(double minimumOrderValue) {
        this.minimumOrderValue = minimumOrderValue;
    }

    // toString()
    @Override
    public String toString() {
        return "SupplierCompany{" +
                "supplierCategory='" + supplierCategory + '\'' +
                ", supplierType='" + supplierType + '\'' +
                ", paymentTerms='" + paymentTerms + '\'' +
                ", paymentMethod='" + paymentMethod + '\'' +
                ", onboardingStatus='" + onboardingStatus + '\'' +
                ", contractStartDate='" + contractStartDate + '\'' +
                ", contractEndDate='" + contractEndDate + '\'' +
                ", rating=" + rating +
                ", leadTimeInDays=" + leadTimeInDays +
                ", minimumOrderValue=" + minimumOrderValue +
                '}';
    }
}

package com.supply365.common.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;



@Entity
@Table(name = "procurement-companies")
public class ProcurementCompany extends Company{
    private String procurementCode;
    private String procurementType;
    private String defaultPaymentTerms;
    private String defaultCurrency;
    private String approvalRequired;
    private String approvalWorkflowId;
    private String purchaseOrderPrefix;
    private String defaultDeliveryAddressId;
    private String creditLimit;
    private String fiscalYearStart;


    // Default constructor
    public ProcurementCompany() {
        super();
    }

    // Parameterized constructor
    public ProcurementCompany(
            String procurementCode,
            String procurementType,
            String defaultPaymentTerms,
            String defaultCurrency,
            String approvalRequired,
            String approvalWorkflowId,
            String purchaseOrderPrefix,
            String defaultDeliveryAddressId,
            String creditLimit,
            String fiscalYearStart) {

        super();

        this.procurementCode = procurementCode;
        this.procurementType = procurementType;
        this.defaultPaymentTerms = defaultPaymentTerms;
        this.defaultCurrency = defaultCurrency;
        this.approvalRequired = approvalRequired;
        this.approvalWorkflowId = approvalWorkflowId;
        this.purchaseOrderPrefix = purchaseOrderPrefix;
        this.defaultDeliveryAddressId = defaultDeliveryAddressId;
        this.creditLimit = creditLimit;
        this.fiscalYearStart = fiscalYearStart;
    }

    // Getters and Setters

    public String getProcurementCode() {
        return procurementCode;
    }

    public void setProcurementCode(String procurementCode) {
        this.procurementCode = procurementCode;
    }

    public String getProcurementType() {
        return procurementType;
    }

    public void setProcurementType(String procurementType) {
        this.procurementType = procurementType;
    }

    public String getDefaultPaymentTerms() {
        return defaultPaymentTerms;
    }

    public void setDefaultPaymentTerms(String defaultPaymentTerms) {
        this.defaultPaymentTerms = defaultPaymentTerms;
    }

    public String getDefaultCurrency() {
        return defaultCurrency;
    }

    public void setDefaultCurrency(String defaultCurrency) {
        this.defaultCurrency = defaultCurrency;
    }

    public String getApprovalRequired() {
        return approvalRequired;
    }

    public void setApprovalRequired(String approvalRequired) {
        this.approvalRequired = approvalRequired;
    }

    public String getApprovalWorkflowId() {
        return approvalWorkflowId;
    }

    public void setApprovalWorkflowId(String approvalWorkflowId) {
        this.approvalWorkflowId = approvalWorkflowId;
    }

    public String getPurchaseOrderPrefix() {
        return purchaseOrderPrefix;
    }

    public void setPurchaseOrderPrefix(String purchaseOrderPrefix) {
        this.purchaseOrderPrefix = purchaseOrderPrefix;
    }

    public String getDefaultDeliveryAddressId() {
        return defaultDeliveryAddressId;
    }

    public void setDefaultDeliveryAddressId(String defaultDeliveryAddressId) {
        this.defaultDeliveryAddressId = defaultDeliveryAddressId;
    }

    public String getCreditLimit() {
        return creditLimit;
    }

    public void setCreditLimit(String creditLimit) {
        this.creditLimit = creditLimit;
    }

    public String getFiscalYearStart() {
        return fiscalYearStart;
    }

    public void setFiscalYearStart(String fiscalYearStart) {
        this.fiscalYearStart = fiscalYearStart;
    }

    // toString()
    @Override
    public String toString() {
        return "ProcurementCompany{" +
                "procurementCode='" + procurementCode + '\'' +
                ", procurementType='" + procurementType + '\'' +
                ", defaultPaymentTerms='" + defaultPaymentTerms + '\'' +
                ", defaultCurrency='" + defaultCurrency + '\'' +
                ", approvalRequired='" + approvalRequired + '\'' +
                ", approvalWorkflowId='" + approvalWorkflowId + '\'' +
                ", purchaseOrderPrefix='" + purchaseOrderPrefix + '\'' +
                ", defaultDeliveryAddressId='" + defaultDeliveryAddressId + '\'' +
                ", creditLimit='" + creditLimit + '\'' +
                ", fiscalYearStart='" + fiscalYearStart + '\'' +
                '}';
    }

}

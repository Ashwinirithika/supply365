package com.supply365.common.models;

import jakarta.persistence.MappedSuperclass;



@MappedSuperclass
public abstract class Company  extends Record {
    private String companyId; // COMP-001, COMP-002
    private String companyName;
    private String legalName;
    private String companyEmail;
    private String contactNumber;
    private String website;
    private String address;
    private String logoImageLink;
    private String taxIdentificationNumber;
    private String registrationNumber;
    private String country;
    private String currency;
    private String status;
    private String description;

    // No-argument constructor
    public Company() {
    }

    // All-argument constructor
    public Company(
            String companyId,
            String companyName,
            String legalName,
            String companyEmail,
            String contactNumber,
            String website,
            String address,
            String logoImageLink,
            String taxIdentificationNumber,
            String registrationNumber,
            String country,
            String currency,
            String status,
            String description) {

        this.companyId = companyId;
        this.companyName = companyName;
        this.legalName = legalName;
        this.companyEmail = companyEmail;
        this.contactNumber = contactNumber;
        this.website = website;
        this.address = address;
        this.logoImageLink = logoImageLink;
        this.taxIdentificationNumber = taxIdentificationNumber;
        this.registrationNumber = registrationNumber;
        this.country = country;
        this.currency = currency;
        this.status = status;
        this.description = description;
    }

    // Getters and Setters

    public String getCompanyId() {
        return companyId;
    }

    public void setCompanyId(String companyId) {
        this.companyId = companyId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getLegalName() {
        return legalName;
    }

    public void setLegalName(String legalName) {
        this.legalName = legalName;
    }

    public String getCompanyEmail() {
        return companyEmail;
    }

    public void setCompanyEmail(String companyEmail) {
        this.companyEmail = companyEmail;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String getWebsite() {
        return website;
    }

    public void setWebsite(String website) {
        this.website = website;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getLogoImageLink() {
        return logoImageLink;
    }

    public void setLogoImageLink(String logoImageLink) {
        this.logoImageLink = logoImageLink;
    }

    public String getTaxIdentificationNumber() {
        return taxIdentificationNumber;
    }

    public void setTaxIdentificationNumber(String taxIdentificationNumber) {
        this.taxIdentificationNumber = taxIdentificationNumber;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    // toString()
    @Override
    public String toString() {
        return "Company{" +
                "companyId='" + companyId + '\'' +
                ", companyName='" + companyName + '\'' +
                ", legalName='" + legalName + '\'' +
                ", companyEmail='" + companyEmail + '\'' +
                ", contactNumber='" + contactNumber + '\'' +
                ", website='" + website + '\'' +
                ", address='" + address + '\'' +
                ", logoImageLink='" + logoImageLink + '\'' +
                ", taxIdentificationNumber='" + taxIdentificationNumber + '\'' +
                ", registrationNumber='" + registrationNumber + '\'' +
                ", country='" + country + '\'' +
                ", currency='" + currency + '\'' +
                ", status='" + status + '\'' +
                ", description='" + description + '\'' +
                '}';
    }

}

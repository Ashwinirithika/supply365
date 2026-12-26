package com.supply365.common.models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;


import java.time.LocalDate;


@Table(name = "employees")
@Entity
public class Employee  extends User {
    private String employeeId;
    private String designation;
    @ManyToOne
    private InternalCompany internalCompany;
    @ManyToOne
    private SupplierCompany supplierCompany;
    @ManyToOne
    private ProcurementCompany procurementCompany;
    @ManyToOne
    private Employee manager;
    private LocalDate joiningDate;
    private String organisation;
    private String costCenter;
    private String baseLocation;


    // Default constructor
    public Employee() {
    }

    // Parameterized constructor
    public Employee(
            String employeeId,
            String designation,
            InternalCompany internalCompany,
            SupplierCompany supplierCompany,
            ProcurementCompany procurementCompany,
            Employee manager,
            LocalDate joiningDate,
            String organisation,
            String costCenter,
            String baseLocation) {

        this.employeeId = employeeId;
        this.designation = designation;
        this.internalCompany = internalCompany;
        this.supplierCompany = supplierCompany;
        this.procurementCompany = procurementCompany;
        this.manager = manager;
        this.joiningDate = joiningDate;
        this.organisation = organisation;
        this.costCenter = costCenter;
        this.baseLocation = baseLocation;
    }

    // Getters and Setters

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public InternalCompany getInternalCompany() {
        return internalCompany;
    }

    public void setInternalCompany(InternalCompany internalCompany) {
        this.internalCompany = internalCompany;
    }

    public SupplierCompany getSupplierCompany() {
        return supplierCompany;
    }

    public void setSupplierCompany(SupplierCompany supplierCompany) {
        this.supplierCompany = supplierCompany;
    }

    public ProcurementCompany getProcurementCompany() {
        return procurementCompany;
    }

    public void setProcurementCompany(ProcurementCompany procurementCompany) {
        this.procurementCompany = procurementCompany;
    }

    public Employee getManager() {
        return manager;
    }

    public void setManager(Employee manager) {
        this.manager = manager;
    }

    public LocalDate getJoiningDate() {
        return joiningDate;
    }

    public void setJoiningDate(LocalDate joiningDate) {
        this.joiningDate = joiningDate;
    }

    public String getOrganisation() {
        return organisation;
    }

    public void setOrganisation(String organisation) {
        this.organisation = organisation;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public String getBaseLocation() {
        return baseLocation;
    }

    public void setBaseLocation(String baseLocation) {
        this.baseLocation = baseLocation;
    }

    // toString()
    @Override
    public String toString() {
        return "Employee{" +
                "employeeId='" + employeeId + '\'' +
                ", designation='" + designation + '\'' +
                ", joiningDate=" + joiningDate +
                ", organisation='" + organisation + '\'' +
                ", costCenter='" + costCenter + '\'' +
                ", baseLocation='" + baseLocation + '\'' +
                '}';
    }

}

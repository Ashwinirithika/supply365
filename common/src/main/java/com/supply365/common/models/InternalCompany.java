package com.supply365.common.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;


@Entity
@Table(name = "internal-companies")
public class InternalCompany extends Company{

    private String ownerName;

    // Default constructor
    public InternalCompany() {
        super();
    }

    // Parameterized constructor
    public InternalCompany(String ownerName) {
        super();
        this.ownerName = ownerName;
    }

    // Getter
    public String getOwnerName() {
        return ownerName;
    }

    // Setter
    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    // toString
    @Override
    public String toString() {
        return "InternalCompany{" +
                "ownerName='" + ownerName + '\'' +
                '}';
    }
}

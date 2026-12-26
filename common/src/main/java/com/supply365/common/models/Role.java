package com.supply365.common.models;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;


import java.util.List;


@Table(name = "roles")
@Entity
public class Role  extends Record {
    private String roleName;
    // What relationship will role model pov what relationship role model will have with operation model
    @OneToMany
    private List<Operation> permissions;
    // This role is having what access to what all operations

    // Default constructor
    public Role() {
        super();
    }

    // Parameterized constructor
    public Role(String roleName, List<Operation> permissions) {
        super();
        this.roleName = roleName;
        this.permissions = permissions;
    }

    // Getters and Setters
    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }

    public List<Operation> getPermissions() {
        return permissions;
    }

    public void setPermissions(List<Operation> permissions) {
        this.permissions = permissions;
    }

    // toString
    @Override
    public String toString() {
        return "Role{" +
                "roleName='" + roleName + '\'' +
                '}';
    }

}

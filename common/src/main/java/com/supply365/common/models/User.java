package com.supply365.common.models;

import jakarta.persistence.ManyToMany;
import jakarta.persistence.MappedSuperclass;


import java.util.List;


@MappedSuperclass
public abstract class User extends Record{
    private String userId;
    private String userName;
    private String workEmail;
    private String personalEmail;
    private String password;
    private String phoneNumber;
    private String address;
    @ManyToMany
    private List<Role> roles;

    // Default constructor
    public User() {
        super();
    }

    // Parameterized constructor
    public User(
            String userId,
            String userName,
            String workEmail,
            String personalEmail,
            String password,
            String phoneNumber,
            String address,
            List<Role> roles) {

        super();

        this.userId = userId;
        this.userName = userName;
        this.workEmail = workEmail;
        this.personalEmail = personalEmail;
        this.password = password;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.roles = roles;
    }

    // Getters and Setters

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getWorkEmail() {
        return workEmail;
    }

    public void setWorkEmail(String workEmail) {
        this.workEmail = workEmail;
    }

    public String getPersonalEmail() {
        return personalEmail;
    }

    public void setPersonalEmail(String personalEmail) {
        this.personalEmail = personalEmail;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public List<Role> getRoles() {
        return roles;
    }

    public void setRoles(List<Role> roles) {
        this.roles = roles;
    }

    // toString()
    @Override
    public String toString() {
        return "User{" +
                "userId='" + userId + '\'' +
                ", userName='" + userName + '\'' +
                ", workEmail='" + workEmail + '\'' +
                ", personalEmail='" + personalEmail + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}

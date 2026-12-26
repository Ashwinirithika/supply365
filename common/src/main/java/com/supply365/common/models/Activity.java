package com.supply365.common.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;


@Table(name = "activities")

@Entity

public class Activity extends Record {
    private String action;
    private String userEmail;

    // Default constructor
    public Activity() {
    }

    // Parameterized constructor
    public Activity(String action, String userEmail) {
        this.action = action;
        this.userEmail = userEmail;
    }

    // Getters
    public String getAction() {
        return action;
    }

    public String getUserEmail() {
        return userEmail;
    }

    // Setters
    public void setAction(String action) {
        this.action = action;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    // toString()
    @Override
    public String toString() {
        return "Activity{" +
                "action='" + action + '\'' +
                ", userEmail='" + userEmail + '\'' +
                '}';

    }

}

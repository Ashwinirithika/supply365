package com.supply365.common.models;

import jakarta.persistence.*;


import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;


@MappedSuperclass
public abstract class Record {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID sysId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    @OneToMany
    private List<Activity> activities;
    private String createdBy;
    private String updatedBy;

    // Default constructor
    public Record() {
    }

    // Parameterized constructor
    public Record(
            UUID sysId,
            LocalDateTime createdAt,
            LocalDateTime updatedAt,
            List<Activity> activities,
            String createdBy,
            String updatedBy) {

        this.sysId = sysId;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.activities = activities;
        this.createdBy = createdBy;
        this.updatedBy = updatedBy;
    }

    // Getters and Setters

    public UUID getSysId() {
        return sysId;
    }

    public void setSysId(UUID sysId) {
        this.sysId = sysId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public List<Activity> getActivities() {
        return activities;
    }

    public void setActivities(List<Activity> activities) {
        this.activities = activities;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public String getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(String updatedBy) {
        this.updatedBy = updatedBy;
    }

    // toString()
    @Override
    public String toString() {
        return "Record{" +
                "sysId=" + sysId +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                ", createdBy='" + createdBy + '\'' +
                ", updatedBy='" + updatedBy + '\'' +
                '}';
    }

}

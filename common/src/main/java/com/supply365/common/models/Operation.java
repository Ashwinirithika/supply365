package com.supply365.common.models;

import com.supply365.common.enums.OperationType;
import jakarta.persistence.*;


@Entity
@Table(name = "operations")
public class Operation extends Record{
    private String operationId;
    @Column(unique = true)
    private String operationName;
    @Enumerated(EnumType.STRING)
    private OperationType operationType;

    // Default constructor
    public Operation() {
        super();
    }

    // Parameterized constructor
    public Operation(
            String operationId,
            String operationName,
            OperationType operationType) {

        super();
        this.operationId = operationId;
        this.operationName = operationName;
        this.operationType = operationType;
    }

    // Getters and Setters

    public String getOperationId() {
        return operationId;
    }

    public void setOperationId(String operationId) {
        this.operationId = operationId;
    }

    public String getOperationName() {
        return operationName;
    }

    public void setOperationName(String operationName) {
        this.operationName = operationName;
    }

    public OperationType getOperationType() {
        return operationType;
    }

    public void setOperationType(OperationType operationType) {
        this.operationType = operationType;
    }

    // toString()
    @Override
    public String toString() {
        return "Operation{" +
                "operationId='" + operationId + '\'' +
                ", operationName='" + operationName + '\'' +
                ", operationType=" + operationType +
                '}';
    }

}

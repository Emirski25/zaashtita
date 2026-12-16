package com.mycompany.laptopservice;

public class RepairOrder {
    private int id;
    private String customerName;
    private String laptopModel;
    private String problemDescription;
    private String status;

    public RepairOrder(int id, String customerName, String laptopModel, String problemDescription, String status) {
        this.id = id;
        this.customerName = customerName;
        this.laptopModel = laptopModel;
        this.problemDescription = problemDescription;
        this.status = status;
    }

    public RepairOrder(String customerName, String laptopModel, String problemDescription, String status) {
        this(0, customerName, laptopModel, problemDescription, status);
    }

    public int getId() {
        return id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getLaptopModel() {
        return laptopModel;
    }

    public String getProblemDescription() {
        return problemDescription;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

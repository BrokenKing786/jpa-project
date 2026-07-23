package com.abhinav.jpa_project.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Product {
    @Id
    private String pId;
    private String  productName;

    public Product(String pId, String productName) {
        this.pId = pId;
        this.productName = productName;
    }

    public String getpId() {
        return pId;
    }

    public Product() {
    }

    public void setpId(String pId) {
        this.pId = pId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }
}

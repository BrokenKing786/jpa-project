package com.abhinav.jpa_project.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Category {
    @Id
    private String cId;
    private String title;

    public String getcId() {
        return cId;
    }

    public void setcId(String cId) {
        this.cId = cId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Category(String cId, String title) {
        this.cId = cId;
        this.title = title;
    }

    public Category() {
    }
}

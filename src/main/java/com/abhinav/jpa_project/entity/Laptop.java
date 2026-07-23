package com.abhinav.jpa_project.entity;

import jakarta.persistence.*;

@Entity
public class Laptop {

    @Column(name = "laptopId")
    @Id
    private int id;
    @OneToOne
    @JoinColumn(name = "student_id")
    private Student student;
    private String model;
    private String brand;


    public Laptop() {
    }


    public Laptop(int id, String model, String brand, Student student) {
        this.id = id;
        this.model = model;
        this.brand = brand;
        this.student = student;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

}


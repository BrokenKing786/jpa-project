package com.abhinav.jpa_project.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer studentId;
    private String name;

    @OneToOne(mappedBy = "student")
    private Laptop laptop;
    private boolean topper;
    private String studentBio;


    // By default, @OneToMany collections are fetched LAZILY.
    @OneToMany(mappedBy = "student")
    private List<Address> addressList;

    public List<Address> getAddressList() {
        return addressList;
    }

    public void setAddressList(List<Address> addressList) {
        this.addressList = addressList;
    }

    public Laptop getLaptop() {
        return laptop;
    }

    public void setLaptop(Laptop laptop) {
        this.laptop = laptop;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public Student() {
    }


    public Student(String name, boolean topper) {
        this.name = name;
        this.topper = topper;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStudentBio() {
        return studentBio;
    }

    public void setStudentBio(String studentBio) {
        this.studentBio = studentBio;
    }

    public boolean isTopper() {
        return topper;
    }

    public void setTopper(boolean topper) {
        this.topper = topper;
    }
}
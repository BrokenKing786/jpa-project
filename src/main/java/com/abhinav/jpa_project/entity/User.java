package com.abhinav.jpa_project.entity;

import jakarta.persistence.*;

@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    @Column(name="user_name",length = 100)
    private String name;
    private int age;
    private boolean underThirty;

    public User() {
    }

    public int getId() {
        return id;
    }

    public User(int id, String name, int age, boolean underThirty) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.underThirty = underThirty;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", underThirty=" + underThirty +
                '}';
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public boolean isUnderThirty() {
        return underThirty;
    }

    public void setUnderThirty(boolean underThirty) {
        this.underThirty = underThirty;
    }
}

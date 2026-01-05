package com.attendance.entity;

import com.attendance.enums.Role;
import jakarta.persistence.*;

@Entity
public class Student {
    @Id
    @Column(name="roll_no")
    private String id;

    @Column(name="first_name",nullable = false)
    private String firstName;
    @Column(name="last_name",nullable = false)
    private String lastName;
    @Column(nullable = false)
    private String email;
 //   @Enumerated(EnumType.STRING)
    private String branch;
    private int Sem;
    @Column(length = 100,nullable = false)
    private String password;




    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getSem() {
        return Sem;
    }

    public void setSem(int sem) {
        this.Sem = sem;
    }





}

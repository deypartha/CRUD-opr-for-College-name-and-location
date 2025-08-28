package com.example.hibernate;

import javax.persistence.*;

@Entity
@Table(name = "college_table")
public class College {
    public College(String name, String clocation) {
        this.name = name;
        this.clocation = clocation;
    }

    @Id
    @Column(name="cid")
    private int cid;

    @Column(name="name")
    private String name;

    @Column(name="clocation")
    private String clocation;

    public College() { }

    public College(int cid, String name, String clocation) {
        this.cid = cid;
        this.name = name;
        this.clocation = clocation;
    }

    // Getters and Setters
    public int getCid() { return cid; }
    public void setCid(int cid) { this.cid = cid; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getClocation() { return clocation; }
    public void setClocation(String clocation) { this.clocation = clocation; }
}

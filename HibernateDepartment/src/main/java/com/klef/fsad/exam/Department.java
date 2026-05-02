package com.klef.fsad.exam;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "department")
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "dept_id")
    private int id;

    @Column(name = "dept_name", nullable = false, length = 100)
    private String name;

    @Column(name = "dept_description", length = 255)
    private String description;

    @Column(name = "dept_date")
    @Temporal(TemporalType.DATE)
    private Date date;

    @Column(name = "dept_status", length = 50)
    private String status;

    @Column(name = "dept_location", length = 100)
    private String location;

    @Column(name = "dept_head", length = 100)
    private String head;

    // Default constructor (required by Hibernate)
    public Department() {
    }

    // Parameterized constructor
    public Department(String name, String description, Date date,
                      String status, String location, String head) {
        this.name        = name;
        this.description = description;
        this.date        = date;
        this.status      = status;
        this.location    = location;
        this.head        = head;
    }

    // Getters and Setters
    public int getId() {
        return id;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getHead() {
        return head;
    }

    public void setHead(String head) {
        this.head = head;
    }

    @Override
    public String toString() {
        return "Department [id=" + id + ", name=" + name + ", description=" + description
                + ", date=" + date + ", status=" + status
                + ", location=" + location + ", head=" + head + "]";
    }
}

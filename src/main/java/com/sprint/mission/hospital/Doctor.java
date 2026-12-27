package com.sprint.mission.hospital;

import jakarta.persistence.*;
import lombok.Getter;

@Entity
@Table(name = "doctors")
@Getter

public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String name;

    @Column(nullable = false, length = 20, unique = false, updatable = false)
    private String licenseNo;

    @ManyToOne(fetch = FetchType.LAZY)         // (1)
    @JoinColumn(name = "dept_id", nullable = true)   // (2)
    private Department department;              // (3) 숫자가 아니라 객체!

    protected Doctor() {}

    public Doctor(String name, String licenseNo, Department department) {
        this.name = name;
        this.licenseNo = licenseNo;
        assignTo(department);    }

    public void assignTo(Department department) {
        this.department = department;
        department.getDoctors().add(this);
    }
}
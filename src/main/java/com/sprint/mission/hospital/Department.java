package com.sprint.mission.hospital;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;


@Entity
@Getter
@Setter
@Table(name = "departments")
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 30, unique = false)   // (4)
    private String name;
    @OneToMany(mappedBy = "department")      // ← 이 한 줄
    private List<Doctor> doctors = new ArrayList<>();

    protected Department() {}                   // (10)
    public Department(String name) {
        this.name = name;
    }


}
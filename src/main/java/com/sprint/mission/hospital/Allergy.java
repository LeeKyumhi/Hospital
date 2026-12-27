package com.sprint.mission.hospital;

import jakarta.persistence.*;
import lombok.Getter;

@Entity
@Table(name = "allergies")
@Getter
public class Allergy {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    protected Allergy() {}

    public Allergy(Patient patient, String name) {
        this.patient = patient;
        this.name = name;
        patient.getAllergies().add(this);
    }

}
package com.sprint.mission.hospital;

import jakarta.persistence.*;

@Entity
@Table(name = "prescriptions")
public class Prescription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "record_id", nullable = false)
    private MedicalRecord record;              // (1) 진료기록 쪽

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "medicine_id", nullable = false)
    private Medicine medicine;                 // (2) 약 쪽

    @Column(nullable = false, length = 50)
    private String dosage;                     // (3) 복용량 — 연결 엔티티의 속성

    protected Prescription() {}

    public Prescription(MedicalRecord record, Medicine medicine, String dosage) {
        this.record = record;
        this.medicine = medicine;
        this.dosage = dosage;
    }
}
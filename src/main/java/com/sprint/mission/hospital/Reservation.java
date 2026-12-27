package com.sprint.mission.hospital;

import jakarta.persistence.*;
import lombok.Getter;

import java.time.LocalDateTime;
@Getter
@Entity
@Table(name = "reservations")
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDateTime reservedAt;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ReservationStatus status = ReservationStatus.RESERVED;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @ManyToOne(fetch = FetchType.LAZY)         // (1)
    @JoinColumn(name = "patient_id", nullable = false)   // (2)
    private Patient patient;

    @ManyToOne(fetch = FetchType.LAZY)         // (1)
    @JoinColumn(name = "doctor_id", nullable = false)   // (2)
    private Doctor doctor;

    protected Reservation() {}

    public Reservation(Patient patient, Doctor doctor, LocalDateTime reservedAt) {
        this.patient = patient;
        this.doctor = doctor;
        this.reservedAt = reservedAt;
    }
    public void confirm() {
        if (status != ReservationStatus.RESERVED) {
            throw new IllegalStateException("확정할 수 없는 상태입니다: " + status);
        }
        this.status = ReservationStatus.CONFIRMED;
    }

    public enum ReservationStatus {
        RESERVED, CONFIRMED, DONE, CANCELED, NO_SHOW
    }
}
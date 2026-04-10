package com.healthcare.patient.entity;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
@Entity
@Table(name = "patients")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Patient {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false) private String firstName;
    @Column(nullable = false) private String lastName;
    @Column(nullable = false, unique = true) private String cin;
    private String email;
    private String phone;
    private LocalDate birthDate;
    private String address;
    // FK vers Doctor Service (on stocke juste l'ID)
    private Long doctorId;
     private String allergies;
    private String antecedents;
    @Column(nullable = false) @Enumerated(EnumType.STRING)
    private PatientStatus status = PatientStatus.ACTIVE;
    public enum PatientStatus { ACTIVE, INACTIVE, ARCHIVED }
}

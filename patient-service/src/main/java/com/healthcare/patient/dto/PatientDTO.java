package com.healthcare.patient.dto;
import com.healthcare.patient.entity.Patient.PatientStatus;
import lombok.*;
import java.time.LocalDate;
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class PatientDTO {
    private Long id;
    private String firstName;
    private String lastName;
    private String cin;
    private String email;
    private String phone;
    private LocalDate birthDate;
    private String address;
    private Long doctorId;
     private String allergies;
    private String antecedents;
    private PatientStatus status;
    
}

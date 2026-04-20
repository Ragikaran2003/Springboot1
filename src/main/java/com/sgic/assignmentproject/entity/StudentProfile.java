package com.sgic.assignmentproject.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentProfile {
    @Id
    private Long id;

    private String bio;
    private String  address;

    @OneToOne
    @JoinColumn(name = "student_id")
    @MapsId
    @JsonIgnoreProperties("studentProfile")
    private Student student;
}

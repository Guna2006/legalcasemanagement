package com.examly.springapp.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String description;
    private String assignedTo;
    private String status;
    private LocalDate dueDate;

    @ManyToOne
    @JoinColumn(name = "case_id")
    private Complaint caseRef;
}

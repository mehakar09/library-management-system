package com.library.library_management.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
public class Periodical {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String type; // NEWSPAPER or MAGAZINE
    private String language;
    private LocalDate issueDate;
    private boolean available = true;
    private Long currentlyWithUserId;
}

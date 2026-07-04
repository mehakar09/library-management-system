package com.library.library_management.model;

import jakarta.persistence.*;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.time.LocalDate;

@Entity
@Data
public class Fine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    @JsonIgnoreProperties({"transactions", "fines"})
    private User user;

    @ManyToOne
    @JoinColumn(name = "transaction_id")
    @JsonIgnoreProperties({"user", "bookCopy"})
    private Transaction transaction;

    private String reason; // DAMAGED, LOST, LATE_RETURN
    private Double amount;
    private boolean paid = false;
    private LocalDate issuedDate;
}
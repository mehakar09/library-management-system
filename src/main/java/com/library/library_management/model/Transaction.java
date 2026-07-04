package com.library.library_management.model;

import jakarta.persistence.*;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.time.LocalDate;

@Entity
@Data
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    @JsonIgnoreProperties({"transactions"})
    private User user;

    @ManyToOne
    @JoinColumn(name = "book_copy_id")
    @JsonIgnoreProperties({"transactions"})
    private BookCopy bookCopy;

    private LocalDate issueDate;
    private LocalDate returnDate;

    private String status = "ISSUED"; // ISSUED, RETURNED, DAMAGED, LOST
}
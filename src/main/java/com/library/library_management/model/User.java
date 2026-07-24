package com.library.library_management.model;

import java.util.List;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    
    @Column(unique = true)
    private String username;
    
    private String password; // will be hashed

    private boolean hasMembership = false;
    private LocalDate membershipExpiryDate;

    @Enumerated(EnumType.STRING)
    private Role role = Role.MEMBER; // MEMBER, ADMIN, LIBRARIAN

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Transaction> transactions;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Fine> fines;
}
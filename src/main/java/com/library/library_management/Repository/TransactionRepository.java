package com.library.library_management.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.library.library_management.model.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByUserId(Long userId);
    List<Transaction> findByBookCopyId(Long bookCopyId);
}
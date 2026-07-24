package com.library.library_management.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.library.library_management.Service.TransactionService;
import com.library.library_management.model.Transaction;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @PostMapping("/issue")
    public Transaction issueBook(
            @RequestParam Long userId,
            @RequestParam Long bookCopyId,
            HttpServletRequest request) {
        String role = (String) request.getAttribute("role");
        if (role == null) {
            throw new RuntimeException("Unauthorized - Please login");
        }
        return transactionService.issueBook(userId, bookCopyId);
    }

    @PutMapping("/return/{transactionId}")
    public Transaction returnBook(
            @PathVariable Long transactionId,
            @RequestParam String condition,
            HttpServletRequest request) {
        String role = (String) request.getAttribute("role");
        if (role == null) {
            throw new RuntimeException("Unauthorized - Please login");
        }
        return transactionService.returnBook(transactionId, condition);
    }

    @GetMapping("/user/{userId}")
    public List<Transaction> getUserTransactions(@PathVariable Long userId, HttpServletRequest request) {
        String role = (String) request.getAttribute("role");
        if (role == null) {
            throw new RuntimeException("Unauthorized - Please login");
        }
        return transactionService.getUserTransactions(userId);
    }

    @GetMapping
    public List<Transaction> getAllTransactions(HttpServletRequest request) {
        String role = (String) request.getAttribute("role");
        if (role == null || !role.equals("ADMIN")) {
            throw new RuntimeException("Unauthorized - Admin access required");
        }
        return transactionService.getAllTransactions();
    }
}
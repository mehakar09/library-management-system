package com.library.library_management.Controller;

import com.library.library_management.model.Book;
import com.library.library_management.model.Transaction;

import jakarta.servlet.http.HttpServletRequest;

import com.library.library_management.Service.BookService;
import com.library.library_management.Service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @Autowired
   private BookService bookService;

    @PostMapping
public Book addBook(@RequestBody Book book, HttpServletRequest request) {
    String role = (String) request.getAttribute("role");
    if (role == null || (!role.equals("ADMIN") && !role.equals("LIBRARIAN"))) {
        throw new RuntimeException("Unauthorized - Admin or Librarian access required");
    }
    return bookService.addBook(book);
}

    @PostMapping("/issue")
    public Transaction issueBook(
            @RequestParam Long userId,
            @RequestParam Long bookCopyId) {
        return transactionService.issueBook(userId, bookCopyId);
    }

    @PutMapping("/return/{transactionId}")
    public Transaction returnBook(
            @PathVariable Long transactionId,
            @RequestParam String condition) {
        return transactionService.returnBook(transactionId, condition);
    }

    @GetMapping("/user/{userId}")
    public List<Transaction> getUserTransactions(@PathVariable Long userId) {
        return transactionService.getUserTransactions(userId);
    }

    @GetMapping
    public List<Transaction> getAllTransactions() {
        return transactionService.getAllTransactions();
    }
}
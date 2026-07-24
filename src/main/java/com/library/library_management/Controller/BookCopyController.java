package com.library.library_management.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.library.library_management.Service.BookCopyService;
import com.library.library_management.model.BookCopy;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/book-copies")
public class BookCopyController {

    @Autowired
    private BookCopyService bookCopyService;

    @GetMapping("/book/{bookId}")
    public List<BookCopy> getCopiesByBook(@PathVariable Long bookId, HttpServletRequest request) {
        String role = (String) request.getAttribute("role");
        if (role == null) {
            throw new RuntimeException("Unauthorized - Please login");
        }
        return bookCopyService.getCopiesByBook(bookId);
    }

    @GetMapping("/book/{bookId}/available-count")
    public long getAvailableCount(@PathVariable Long bookId, HttpServletRequest request) {
        String role = (String) request.getAttribute("role");
        if (role == null) {
            throw new RuntimeException("Unauthorized - Please login");
        }
        return bookCopyService.countAvailableCopies(bookId);
    }

    @PutMapping("/{copyId}/mark-damaged")
    public BookCopy markDamaged(@PathVariable Long copyId, HttpServletRequest request) {
        String role = (String) request.getAttribute("role");
        if (role == null || (!role.equals("ADMIN") && !role.equals("LIBRARIAN"))) {
            throw new RuntimeException("Unauthorized - Admin or Librarian access required");
        }
        return bookCopyService.markDamaged(copyId);
    }
}
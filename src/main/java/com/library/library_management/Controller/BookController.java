package com.library.library_management.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.library.library_management.Service.BookCopyService;
import com.library.library_management.Service.BookService;
import com.library.library_management.model.Book;
import com.library.library_management.model.BookCopy;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @Autowired
    private BookCopyService bookCopyService;

    @PostMapping
    public Book addBook(@RequestBody Book book, HttpServletRequest request) {
        String role = (String) request.getAttribute("role");
        if (role == null || (!role.equals("ADMIN") && !role.equals("LIBRARIAN"))) {
            throw new RuntimeException("Unauthorized - Admin or Librarian access required");
        }
        return bookService.addBook(book);
    }

    @GetMapping
    public List<Book> getAllBooks(HttpServletRequest request) {
        String role = (String) request.getAttribute("role");
        if (role == null) {
            throw new RuntimeException("Unauthorized - Please login");
        }
        return bookService.getAllBooks();
    }

    @GetMapping("/{id}")
    public Book getBookById(@PathVariable Long id, HttpServletRequest request) {
        String role = (String) request.getAttribute("role");
        if (role == null) {
            throw new RuntimeException("Unauthorized - Please login");
        }
        return bookService.getBookById(id);
    }

    @PostMapping("/{bookId}/copies")
    public BookCopy addCopy(@PathVariable Long bookId, HttpServletRequest request) {
        String role = (String) request.getAttribute("role");
        if (role == null || (!role.equals("ADMIN") && !role.equals("LIBRARIAN"))) {
            throw new RuntimeException("Unauthorized - Admin or Librarian access required");
        }
        Book book = bookService.getBookById(bookId);
        return bookCopyService.addCopy(book);
    }
}
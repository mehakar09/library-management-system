package com.library.library_management.Controller;

import com.library.library_management.model.Book;
import com.library.library_management.model.BookCopy;
import com.library.library_management.Service.BookCopyService;
import com.library.library_management.Service.BookService;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    @GetMapping("/{id}")
    public Book getBookById(@PathVariable Long id) {
        return bookService.getBookById(id);
    }

    @PostMapping("/{bookId}/copies")
    public BookCopy addCopy(@PathVariable Long bookId) {
        Book book = bookService.getBookById(bookId);
        return bookCopyService.addCopy(book);
    }
}
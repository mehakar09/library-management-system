package com.library.library_management.Controller;

import com.library.library_management.model.BookCopy;
import com.library.library_management.Service.BookCopyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/book-copies")
public class BookCopyController {

    @Autowired
    private BookCopyService bookCopyService;

    @GetMapping("/book/{bookId}")
    public List<BookCopy> getCopiesByBook(@PathVariable Long bookId) {
        return bookCopyService.getCopiesByBook(bookId);
    }

    @GetMapping("/book/{bookId}/available-count")
    public long getAvailableCount(@PathVariable Long bookId) {
        return bookCopyService.countAvailableCopies(bookId);
    }

    @PutMapping("/{copyId}/mark-damaged")
    public BookCopy markDamaged(@PathVariable Long copyId) {
        return bookCopyService.markDamaged(copyId);
    }
}
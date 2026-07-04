package com.library.library_management.Service;

import com.library.library_management.model.Book;
import com.library.library_management.model.BookCopy;
import com.library.library_management.Repository.BookCopyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BookCopyService {

    @Autowired
    private BookCopyRepository bookCopyRepository;

    public BookCopy addCopy(Book book) {
        BookCopy copy = new BookCopy();
        copy.setBook(book);
        copy.setAvailable(true);
        copy.setBookCondition("GOOD");
        return bookCopyRepository.save(copy);
    }

    public List<BookCopy> getCopiesByBook(Long bookId) {
        return bookCopyRepository.findByBookId(bookId);
    }

    public long countAvailableCopies(Long bookId) {
        return bookCopyRepository.findByBookId(bookId)
                .stream()
                .filter(BookCopy::isAvailable)
                .count();
    }

    public BookCopy markDamaged(Long copyId) {
        BookCopy copy = bookCopyRepository.findById(copyId)
                .orElseThrow(() -> new RuntimeException("Copy not found"));
        copy.setBookCondition("DAMAGED");
        copy.setAvailable(false);
        return bookCopyRepository.save(copy);
    }
}
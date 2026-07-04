package com.library.library_management.Service;
import com.library.library_management.Repository.FineRepository;
import com.library.library_management.model.Fine;
import com.library.library_management.model.BookCopy;
import com.library.library_management.model.Transaction;
import com.library.library_management.model.User;
import com.library.library_management.Repository.BookCopyRepository;
import com.library.library_management.Repository.FineRepository;
import com.library.library_management.Repository.TransactionRepository;
import com.library.library_management.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class TransactionService {
    @Autowired
    private FineRepository fineRepository;
    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BookCopyRepository bookCopyRepository;

    public Transaction issueBook(Long userId, Long bookCopyId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!user.isHasMembership()) {
            throw new RuntimeException("User does not have membership. Cannot borrow books.");
        }

        BookCopy copy = bookCopyRepository.findById(bookCopyId)
                .orElseThrow(() -> new RuntimeException("Book copy not found"));

        if (!copy.isAvailable()) {
            throw new RuntimeException("This book copy is not available.");
        }

        copy.setAvailable(false);
        bookCopyRepository.save(copy);

        Transaction transaction = new Transaction();
        transaction.setUser(user);
        transaction.setBookCopy(copy);
        transaction.setIssueDate(LocalDate.now());
        transaction.setStatus("ISSUED");

        return transactionRepository.save(transaction);
    }

    public Transaction returnBook(Long transactionId, String condition) {
    Transaction transaction = transactionRepository.findById(transactionId)
            .orElseThrow(() -> new RuntimeException("Transaction not found"));

    BookCopy copy = transaction.getBookCopy();
    copy.setBookCondition(condition);

    if (condition.equals("DAMAGED") || condition.equals("LOST")) {
        copy.setAvailable(false);
        transaction.setStatus(condition);

        Fine fine = new Fine();
        fine.setUser(transaction.getUser());
        fine.setTransaction(transaction);
        fine.setReason(condition);
        fine.setAmount(condition.equals("LOST") ? 500.0 : 200.0);
        fine.setIssuedDate(LocalDate.now());
        fineRepository.save(fine);

    } else {
        copy.setAvailable(true);
        transaction.setStatus("RETURNED");
    }

    copy.setAvailable(condition.equals("GOOD"));
    bookCopyRepository.save(copy);

    transaction.setReturnDate(LocalDate.now());
    return transactionRepository.save(transaction);
}

    public List<Transaction> getUserTransactions(Long userId) {
        return transactionRepository.findByUserId(userId);
    }

    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }
}
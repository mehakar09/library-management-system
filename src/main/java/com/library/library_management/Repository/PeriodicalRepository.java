package com.library.library_management.Repository;

import com.library.library_management.model.Periodical;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.time.LocalDate;

public interface PeriodicalRepository extends JpaRepository<Periodical, Long> {
    List<Periodical> findByType(String type);
    List<Periodical> findByIssueDate(LocalDate date);
    List<Periodical> findByTypeAndIssueDate(String type, LocalDate date);
}

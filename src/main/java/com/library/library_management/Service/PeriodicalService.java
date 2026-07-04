package com.library.library_management.Service;

import com.library.library_management.model.Periodical;
import com.library.library_management.Repository.PeriodicalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class PeriodicalService {

    @Autowired
    private PeriodicalRepository periodicalRepository;

    public Periodical addPeriodical(Periodical periodical) {
        periodical.setIssueDate(LocalDate.now());
        return periodicalRepository.save(periodical);
    }

    public List<Periodical> getTodaysPeriodicals() {
        return periodicalRepository.findByIssueDate(LocalDate.now());
    }

    public List<Periodical> getTodaysNewspapers() {
        return periodicalRepository.findByTypeAndIssueDate("NEWSPAPER", LocalDate.now());
    }

    public List<Periodical> getTodaysMagazines() {
        return periodicalRepository.findByTypeAndIssueDate("MAGAZINE", LocalDate.now());
    }

    public Periodical markInUse(Long id, Long userId) {
        Periodical periodical = periodicalRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Periodical not found"));
        periodical.setAvailable(false);
        periodical.setCurrentlyWithUserId(userId);
        return periodicalRepository.save(periodical);
    }

    public Periodical markReturned(Long id) {
        Periodical periodical = periodicalRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Periodical not found"));
        periodical.setAvailable(true);
        periodical.setCurrentlyWithUserId(null);
        return periodicalRepository.save(periodical);
    }

    public List<Periodical> getAllPeriodicals() {
        return periodicalRepository.findAll();
    }
}
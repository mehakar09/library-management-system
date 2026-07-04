package com.library.library_management.Controller;

import com.library.library_management.model.Periodical;
import com.library.library_management.Service.PeriodicalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/periodicals")
public class PeriodicalController {

    @Autowired
    private PeriodicalService periodicalService;

    @PostMapping
    public Periodical addPeriodical(@RequestBody Periodical periodical) {
        return periodicalService.addPeriodical(periodical);
    }

    @GetMapping
    public List<Periodical> getAllPeriodicals() {
        return periodicalService.getAllPeriodicals();
    }

    @GetMapping("/today")
    public List<Periodical> getTodaysPeriodicals() {
        return periodicalService.getTodaysPeriodicals();
    }

    @GetMapping("/today/newspapers")
    public List<Periodical> getTodaysNewspapers() {
        return periodicalService.getTodaysNewspapers();
    }

    @GetMapping("/today/magazines")
    public List<Periodical> getTodaysMagazines() {
        return periodicalService.getTodaysMagazines();
    }

    @PutMapping("/{id}/mark-in-use")
    public Periodical markInUse(@PathVariable Long id, @RequestParam Long userId) {
        return periodicalService.markInUse(id, userId);
    }

    @PutMapping("/{id}/mark-returned")
    public Periodical markReturned(@PathVariable Long id) {
        return periodicalService.markReturned(id);
    }
}
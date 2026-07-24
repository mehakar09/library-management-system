package com.library.library_management.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.library.library_management.Service.PeriodicalService;
import com.library.library_management.model.Periodical;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/periodicals")
public class PeriodicalController {

    @Autowired
    private PeriodicalService periodicalService;

    @PostMapping
    public Periodical addPeriodical(@RequestBody Periodical periodical, HttpServletRequest request) {
        String role = (String) request.getAttribute("role");
        if (role == null || (!role.equals("ADMIN") && !role.equals("LIBRARIAN"))) {
            throw new RuntimeException("Unauthorized - Admin or Librarian access required");
        }
        return periodicalService.addPeriodical(periodical);
    }

    @GetMapping
    public List<Periodical> getAllPeriodicals(HttpServletRequest request) {
        String role = (String) request.getAttribute("role");
        if (role == null) {
            throw new RuntimeException("Unauthorized - Please login");
        }
        return periodicalService.getAllPeriodicals();
    }

    @GetMapping("/today")
    public List<Periodical> getTodaysPeriodicals(HttpServletRequest request) {
        String role = (String) request.getAttribute("role");
        if (role == null) {
            throw new RuntimeException("Unauthorized - Please login");
        }
        return periodicalService.getTodaysPeriodicals();
    }

    @GetMapping("/today/newspapers")
    public List<Periodical> getTodaysNewspapers(HttpServletRequest request) {
        String role = (String) request.getAttribute("role");
        if (role == null) {
            throw new RuntimeException("Unauthorized - Please login");
        }
        return periodicalService.getTodaysNewspapers();
    }

    @GetMapping("/today/magazines")
    public List<Periodical> getTodaysMagazines(HttpServletRequest request) {
        String role = (String) request.getAttribute("role");
        if (role == null) {
            throw new RuntimeException("Unauthorized - Please login");
        }
        return periodicalService.getTodaysMagazines();
    }

    @PutMapping("/{id}/mark-in-use")
    public Periodical markInUse(@PathVariable Long id, @RequestParam Long userId, HttpServletRequest request) {
        String role = (String) request.getAttribute("role");
        if (role == null) {
            throw new RuntimeException("Unauthorized - Please login");
        }
        return periodicalService.markInUse(id, userId);
    }

    @PutMapping("/{id}/mark-returned")
    public Periodical markReturned(@PathVariable Long id, HttpServletRequest request) {
        String role = (String) request.getAttribute("role");
        if (role == null) {
            throw new RuntimeException("Unauthorized - Please login");
        }
        return periodicalService.markReturned(id);
    }
}
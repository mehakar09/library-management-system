package com.library.library_management.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.library.library_management.Service.FineService;
import com.library.library_management.model.Fine;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/fines")
public class FineController {

    @Autowired
    private FineService fineService;

    @GetMapping
    public List<Fine> getAllFines(HttpServletRequest request) {
        String role = (String) request.getAttribute("role");
        if (role == null || !role.equals("ADMIN")) {
            throw new RuntimeException("Unauthorized - Admin access required");
        }
        return fineService.getAllFines();
    }

    @GetMapping("/user/{userId}")
    public List<Fine> getFinesByUser(@PathVariable Long userId, HttpServletRequest request) {
        String role = (String) request.getAttribute("role");
        if (role == null) {
            throw new RuntimeException("Unauthorized - Please login");
        }
        return fineService.getFinesByUser(userId);
    }

    @GetMapping("/unpaid")
    public List<Fine> getUnpaidFines(HttpServletRequest request) {
        String role = (String) request.getAttribute("role");
        if (role == null || !role.equals("ADMIN")) {
            throw new RuntimeException("Unauthorized - Admin access required");
        }
        return fineService.getUnpaidFines();
    }

    @PutMapping("/{fineId}/pay")
    public Fine markFineAsPaid(@PathVariable Long fineId, HttpServletRequest request) {
        String role = (String) request.getAttribute("role");
        if (role == null) {
            throw new RuntimeException("Unauthorized - Please login");
        }
        return fineService.markFineAsPaid(fineId);
    }
}
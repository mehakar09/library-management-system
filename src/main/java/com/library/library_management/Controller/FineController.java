package com.library.library_management.Controller;

import com.library.library_management.model.Fine;
import com.library.library_management.Service.FineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/fines")
public class FineController {

    @Autowired
    private FineService fineService;

    @GetMapping
    public List<Fine> getAllFines() {
        return fineService.getAllFines();
    }

    @GetMapping("/user/{userId}")
    public List<Fine> getFinesByUser(@PathVariable Long userId) {
        return fineService.getFinesByUser(userId);
    }

    @GetMapping("/unpaid")
    public List<Fine> getUnpaidFines() {
        return fineService.getUnpaidFines();
    }

    @PutMapping("/{fineId}/pay")
    public Fine markFineAsPaid(@PathVariable Long fineId) {
        return fineService.markFineAsPaid(fineId);
    }
}

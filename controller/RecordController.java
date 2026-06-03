package org.example.btth.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/records")
public class RecordController {

    @PreAuthorize(
            "hasAnyRole('PATIENT','NURSE','DOCTOR')"
    )
    @GetMapping("/{id}")
    public String getRecord(
            @PathVariable Long id) {

        return "Medical Record ID = " + id;
    }

    @PreAuthorize(
            "hasRole('ADMIN') and " +
                    "hasAuthority('HARD_DELETE')"
    )
    @DeleteMapping("/{id}")
    public String deleteRecord(
            @PathVariable Long id) {

        return "Record " + id + " deleted successfully";
    }
}
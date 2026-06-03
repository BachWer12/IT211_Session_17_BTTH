package org.example.btth.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/prescriptions")
public class PrescriptionController {

    @PreAuthorize(
            "hasRole('DOCTOR') and " +
                    "hasAuthority('WRITE_PRESCRIPTION')"
    )
    @PostMapping
    public String createPrescription() {

        return "Prescription created successfully";
    }
}
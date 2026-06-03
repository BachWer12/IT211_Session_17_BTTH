package org.example.btth.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class PublicController {

    @GetMapping("/api/public/departments")
    public List<String> getDepartments() {

        return List.of(
                "Cardiology",
                "Neurology",
                "Pediatrics",
                "Emergency",
                "Orthopedics"
        );
    }
}
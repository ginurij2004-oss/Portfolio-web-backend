package com.ginuri.portfolio_backend.controller;

import com.ginuri.portfolio_backend.dto.ContactRequest;
import com.ginuri.portfolio_backend.service.ContactService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/contact")
@CrossOrigin(origins = "http://localhost:5173")
public class ContactController {

    @Autowired
    private ContactService contactService;

    @PostMapping
    public ResponseEntity<Map<String, String>> sendMessage(@Valid @RequestBody ContactRequest request) {
        contactService.sendContactMessage(request);
        return ResponseEntity.ok(Map.of("message", "Message sent successfully"));
    }
}

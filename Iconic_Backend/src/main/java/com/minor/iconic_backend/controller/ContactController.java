package com.minor.iconic_backend.controller;
import com.minor.iconic_backend.dto.ContactRequest;

import com.minor.iconic_backend.service.EmailService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
 @RestController
 @RequestMapping("/api/contact")
 @CrossOrigin(origins="http://127.0.0.1:5500")
 public class ContactController{
    private final EmailService emailService;
    public ContactController(EmailService emailService){
        this.emailService=emailService;
    }
    
    @PostMapping
    public ResponseEntity<String> sendMessage(@Valid @RequestBody ContactRequest request ){
        emailService.sendContactEmail(request);

        return ResponseEntity.ok("Message sent successfully!");
    }
 }
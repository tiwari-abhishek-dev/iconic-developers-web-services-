package com.minor.iconic_backend.controller;
import com.minor.iconic_backend.dto.ContactRequest;
import com.minor.iconic_backend.service.ContactService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
 @RestController
 @RequestMapping("/api/contact")
 @CrossOrigin(origins="http://127.0.0.1:5500")
 public class ContactController{
    private final ContactService contactService;

    public ContactController(ContactService contactService){
        this.contactService=contactService;
    }
    @PostMapping
    public ResponseEntity<Map<String,String>> submitEnquiry(
        @Valid @RequestBody ContactRequest request
    )
    {
        contactService.saveEnquiry(request);
        return ResponseEntity.ok(Map.of("message","Your enquiry has been submitted successfully!"));
    }
   
 }
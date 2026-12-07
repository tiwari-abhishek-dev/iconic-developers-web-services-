package com.minor.iconic_backend.service;

import com.minor.iconic_backend.dto.ContactRequest;

import com.minor.iconic_backend.entity.Enquiry;
import com.minor.iconic_backend.entity.ServiceOption;

import com.minor.iconic_backend.repository.EnquiryRepository;
import com.minor.iconic_backend.repository.ServiceRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;
import java.util.HashSet;
import java.util.Objects;

@Service
public class ContactService {

    private final EnquiryRepository enquiryRepository;

    private final ServiceRepository serviceRepository;

    private final EmailService emailService;


    // Constructor Injection

    public ContactService(
            EnquiryRepository enquiryRepository,
            ServiceRepository serviceRepository,
            EmailService emailService) {

        this.enquiryRepository = enquiryRepository;

        this.serviceRepository = serviceRepository;

        this.emailService = emailService;
    }


    @Transactional
    public void saveEnquiry(ContactRequest request) {

        // STEP 1: Get selected services

        List<String> selectedNames =
                request.getSelectedEnquiry();

        if (selectedNames == null || selectedNames.isEmpty()) {
            throw new IllegalArgumentException(
                "Please select at least one service"
            );
        }

        // STEP 2: Prevent duplicate service names

        Set<String> uniqueNames =
                new HashSet<>(selectedNames);

        if (uniqueNames.size() != selectedNames.size()) {
            throw new IllegalArgumentException(
                "Duplicate services are not allowed"
            );
        }

        // STEP 3: Validate Other service

        boolean otherSelected =
                selectedNames.contains("Other Services");

        String otherMessage =
                request.getOtherService_enquiry();

        if (otherSelected &&
                (otherMessage == null ||
                 otherMessage.isBlank())) {

            throw new IllegalArgumentException(
                "Please describe your Other service requirement"
            );
        }

        if (!otherSelected) {
            otherMessage = null;
        }

        // STEP 4: Fetch services from database

        List<ServiceOption> services =
                serviceRepository.findByServiceNameInAndActiveTrue(
                    selectedNames
                );

        // Verify all requested services exist

        if (services.size() != uniqueNames.size()) {

            throw new IllegalArgumentException(
                "One or more selected services are invalid"
            );
        }

        // STEP 5: Create Enquiry Entity

        Enquiry enquiry = new Enquiry();

        enquiry.setClientName(request.getName());

        enquiry.setEmail(request.getEmail());

        enquiry.setCity(request.getCity());

        enquiry.setPhone(request.getPhone_no());

        enquiry.setOtherMessage(otherMessage);

        enquiry.setClientMessage(
            request.getClient_message()
        );

        enquiry.setStatus("UNREAD");

        // STEP 6: Associate selected services

        enquiry.setSelectedServices(
            new HashSet<>(services)
        );

        // STEP 7: Save enquiry in database

        Enquiry savedEnquiry =
                enquiryRepository.save(enquiry);

        // STEP 8: Send email notification

        try {

            emailService.sendContactEmail(request);

        }
        catch (Exception exception) {

            // Email failure should not discard saved enquiry.
            System.err.println(
                "Email notification failed: "
                + exception.getMessage()
            );
        }

    }
}

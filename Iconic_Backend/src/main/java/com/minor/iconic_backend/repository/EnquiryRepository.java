package com.minor.iconic_backend.repository;

import com.minor.iconic_backend.entity.Enquiry;

import org.springframework.data.jpa.repository.JpaRepository;

public interface EnquiryRepository
        extends JpaRepository<Enquiry, Long> {

}
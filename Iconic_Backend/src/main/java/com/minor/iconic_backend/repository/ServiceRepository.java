package com.minor.iconic_backend.repository;

import com.minor.iconic_backend.entity.ServiceOption;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ServiceRepository
        extends JpaRepository<ServiceOption, Long> {

    List<ServiceOption> findByServiceNameInAndActiveTrue(
        List<String> serviceNames
    );

}

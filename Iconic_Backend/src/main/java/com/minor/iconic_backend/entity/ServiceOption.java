package com.minor.iconic_backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "services")
public class ServiceOption {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "service_id")
    private Long serviceId;

    @Column(name = "service_name",
            nullable = false,
            unique = true,
            length = 100)
    private String serviceName;

    @Column(name = "is_active",
            nullable = false)
    private boolean active = true;


    public Long getServiceId() {
        return serviceId;
    }

    public void setServiceId(Long serviceId) {
        this.serviceId = serviceId;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
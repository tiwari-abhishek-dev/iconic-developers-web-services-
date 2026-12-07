package com.minor.iconic_backend.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "enquiries")
public class Enquiry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "enquiry_id")
    private Long enquiryId;

    @Column(name = "client_name",
            nullable = false,
            length = 50)
    private String clientName;

    @Column(nullable = false,
            length = 254)
    private String email;

    @Column(nullable = false,
            length = 20)
    private String city;

    @Column(nullable = false,
            length = 20)
    private String phone;

    @Column(name = "other_message",
            length = 1000)
    private String otherMessage;

    @Column(name = "client_message",
            nullable = false,
            length = 500)
    private String clientMessage;

    @Column(nullable = false,
            length = 10)
    private String status = "UNREAD";

    @Column(name = "created_at",
            nullable = false,
            updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at",
            nullable = false)
    private LocalDateTime updatedAt;


    // Many-to-Many Relationship

    @ManyToMany
    @JoinTable(
        name = "enquiry_services",

        joinColumns = @JoinColumn(
            name = "enquiry_id"
        ),

        inverseJoinColumns = @JoinColumn(
            name = "service_id"
        )
    )
    private Set<ServiceOption> selectedServices =
            new HashSet<>();


    // Automatically set timestamps

    @PrePersist
    protected void onCreate() {

        LocalDateTime now = LocalDateTime.now();

        createdAt = now;
        updatedAt = now;
    }

    @PreUpdate
    protected void onUpdate() {

        updatedAt = LocalDateTime.now();
    }


    // Getters and Setters

    public Long getEnquiryId() {
        return enquiryId;
    }

    public void setEnquiryId(Long enquiryId) {
        this.enquiryId = enquiryId;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getOtherMessage() {
        return otherMessage;
    }

    public void setOtherMessage(String otherMessage) {
        this.otherMessage = otherMessage;
    }

    public String getClientMessage() {
        return clientMessage;
    }

    public void setClientMessage(String clientMessage) {
        this.clientMessage = clientMessage;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public Set<ServiceOption> getSelectedServices() {
        return selectedServices;
    }

    public void setSelectedServices(
            Set<ServiceOption> selectedServices) {

        this.selectedServices = selectedServices;
    }
}
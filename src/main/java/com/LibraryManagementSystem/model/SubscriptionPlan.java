package com.LibraryManagementSystem.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SubscriptionPlan{

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false,unique = true)
    private String  planCode;


    @Column(nullable = false,unique = true)
    private String name;

    private String description;

    @Column(nullable = false)
    private String durationDays;

    @Column(nullable = false)
    private String price;

    private String currency = "INR";


    @Column(nullable = false)
    @Positive(message = "Max Book must be positive")
    private Integer maxBookAllowed;


    @Positive(message = "Max Book must be positive")
    @Column(nullable = false)
    private Integer maxDaysPerBook;


    private String badgeText;
    private Boolean isActive = true;
    private Boolean  isFeatured = false;
    private Integer displayOrder = 0;
    private String adminNotes;


    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;


    private String createdBy;
    private String updatedBy;



}

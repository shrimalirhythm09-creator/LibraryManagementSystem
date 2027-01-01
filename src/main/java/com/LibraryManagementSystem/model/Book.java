package com.LibraryManagementSystem.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.AssertTrue;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false, unique = true)
    private String isbn;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String author;

    @ManyToOne
    @JoinColumn(name = "genre_id", nullable = false)
    private Genre genre;

    private String publisher;

    private LocalDate publishedDate;

    private String language;

    private Integer pages;

    private String description;

    @Column(nullable = false)
    @Builder.Default
    private Integer availableCopies = 0;

    @Column(nullable = false)
    private Integer totalCopies;

    private BigDecimal price;

    private String genreName;

    private String genreCode;

    // Read-only mapping of the genre foreign key
    @Column(name = "genre_id", insertable = false, updatable = false)
    private Long genreId;

    private String coverImageUrl;

    @Column(nullable = false)
    private Boolean active = true;


    @CreationTimestamp
    @Column(nullable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(nullable = false)
    private LocalDateTime updatedAt;

    @AssertTrue(message = "Available copies cannot exceed total copies")
    public boolean isAvailableCopiesIsValid() {

        if (totalCopies == null || availableCopies == null) {
            return true;
        }

        return availableCopies <= totalCopies;
    }
}

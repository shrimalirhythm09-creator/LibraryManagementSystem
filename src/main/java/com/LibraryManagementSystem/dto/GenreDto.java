package com.LibraryManagementSystem.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.w3c.dom.stylesheets.LinkStyle;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GenreDto {

    private Long  id;

    private String code;

    private String name;

    private String  description;
    private Long parentGenreId;
    private Integer displayOrder = 0;
    private String parentGenreNeme;

    private Boolean active;
    private Long bookCount;
    private List<GenreDto> subGenre;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}

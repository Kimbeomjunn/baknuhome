package org.zerock.baknupage.dto;

import jakarta.validation.constraints.NotEmpty;

import java.time.LocalDateTime;

public class photodto {
    @NotEmpty
    private Long id;

    @NotEmpty
    private String imagepath;

    @NotEmpty
    private LocalDateTime updatedate;


}

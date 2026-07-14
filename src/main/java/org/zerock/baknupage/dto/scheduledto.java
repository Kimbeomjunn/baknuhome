package org.zerock.baknupage.dto;

import jakarta.validation.constraints.NotEmpty;

import java.time.LocalDate;

public class scheduledto {
    @NotEmpty
    private Long id;

    @NotEmpty
    private LocalDate date;

    @NotEmpty
    private String title;

}

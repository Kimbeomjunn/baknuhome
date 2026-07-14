package org.zerock.baknupage.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MenuImageResponseDto {
    private String lunchImageUrl;
    private String snackImageUrl;
}

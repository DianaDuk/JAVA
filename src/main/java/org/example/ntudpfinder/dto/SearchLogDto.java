package org.example.ntudpfinder.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SearchLogDto {

    private Long id;
    private String query;
    private LocalDateTime searchedAt;
    private int resultCount;
}
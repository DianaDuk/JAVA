package org.example.ntudpfinder.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserCourseDto {

    private Long id;
    private Long courseId;
    private String name;
    private String url;
    private String category;
    private String teachers;
    private LocalDateTime addedAt;
}
package org.example.ntudpfinder.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CourseDto {

    private Long courseId;
    private String name;
    private String url;
    private String category;
    private List<String> teachers;
}
package org.example.ntudpfinder.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AddCourseRequest {

    private Long courseId;
    private String name;
    private String url;
    private String category;
    private String teachers;
}
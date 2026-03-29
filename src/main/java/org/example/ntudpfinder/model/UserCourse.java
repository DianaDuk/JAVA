package org.example.ntudpfinder.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "user_courses")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserCourse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String sessionId;

    @Column(nullable = false)
    private Long courseId;

    @Column(nullable = false, length = 512)
    private String courseName;

    @Column(nullable = false, length = 512)
    private String courseUrl;

    @Column(length = 512)
    private String category;

    @Column(length = 1024)
    private String teachers;

    @Column(nullable = false)
    private LocalDateTime addedAt;
}
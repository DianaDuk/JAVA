package org.example.ntudpfinder.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "cached_results")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CachedResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "search_log_id", nullable = false)
    private SearchLog searchLog;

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
}
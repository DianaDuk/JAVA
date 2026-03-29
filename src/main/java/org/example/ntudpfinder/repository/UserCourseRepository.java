package org.example.ntudpfinder.repository;

import org.example.ntudpfinder.model.UserCourse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserCourseRepository extends JpaRepository<UserCourse, Long> {

    List<UserCourse> findBySessionIdOrderByAddedAtDesc(String sessionId);

    Optional<UserCourse> findBySessionIdAndCourseId(String sessionId, Long courseId);

    void deleteBySessionIdAndCourseId(String sessionId, Long courseId);

    long countBySessionId(String sessionId);
}
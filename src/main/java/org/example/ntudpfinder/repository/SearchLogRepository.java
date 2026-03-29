package org.example.ntudpfinder.repository;

import org.example.ntudpfinder.model.SearchLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface SearchLogRepository extends JpaRepository<SearchLog, Long> {

    Optional<SearchLog> findTopByQueryIgnoreCaseAndSearchedAtAfterOrderBySearchedAtDesc(
            String query, LocalDateTime after);

    List<SearchLog> findTop10ByOrderBySearchedAtDesc();
}
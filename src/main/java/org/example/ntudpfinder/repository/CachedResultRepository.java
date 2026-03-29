package org.example.ntudpfinder.repository;

import org.example.ntudpfinder.model.CachedResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CachedResultRepository extends JpaRepository<CachedResult, Long> {

    List<CachedResult> findBySearchLogId(Long searchLogId);
}
package org.example.ntudpfinder.mapper;

import org.example.ntudpfinder.dto.SearchLogDto;
import org.example.ntudpfinder.model.SearchLog;
import org.springframework.stereotype.Component;

@Component
public class SearchLogMapper {

    public SearchLogDto toDto(SearchLog entity) {
        int count = (entity.getCachedResults() == null) ? 0 : entity.getCachedResults().size();
        return SearchLogDto.builder()
                .id(entity.getId())
                .query(entity.getQuery())
                .searchedAt(entity.getSearchedAt())
                .resultCount(count)
                .build();
    }
}
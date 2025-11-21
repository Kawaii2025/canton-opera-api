package com.cantonopera.api.mapper;

import com.cantonopera.api.dto.UserFavoriteDTO;
import com.cantonopera.api.entity.UserFavorite;
import org.springframework.stereotype.Component;

@Component
public class UserFavoriteMapper {

    public UserFavoriteDTO toDto(UserFavorite uf) {
        if (uf == null) return null;
        return UserFavoriteDTO.builder()
                .id(uf.getId())
                .userId(uf.getUser() != null ? uf.getUser().getId() : null)
                .performanceId(uf.getPerformance() != null ? uf.getPerformance().getId() : null)
                .createdAt(uf.getCreatedAt() != null ? uf.getCreatedAt().toString() : null)
                .build();
    }
}

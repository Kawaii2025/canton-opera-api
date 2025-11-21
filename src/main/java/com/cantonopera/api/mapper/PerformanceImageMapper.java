package com.cantonopera.api.mapper;

import com.cantonopera.api.dto.PerformanceImageDTO;
import com.cantonopera.api.entity.PerformanceImage;
import org.springframework.stereotype.Component;

@Component
public class PerformanceImageMapper {

    public PerformanceImageDTO toDto(PerformanceImage img) {
        if (img == null) return null;
        return PerformanceImageDTO.builder()
                .id(img.getId())
                .performanceId(img.getPerformance() != null ? img.getPerformance().getId() : null)
                .imageUrl(img.getImageUrl())
                .imageType(img.getImageType() != null ? img.getImageType().name() : null)
                .displayOrder(img.getDisplayOrder())
                .createdAt(img.getCreatedAt() != null ? img.getCreatedAt().toString() : null)
                .build();
    }
}

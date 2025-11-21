package com.cantonopera.api.mapper;

import com.cantonopera.api.dto.ProductionDTO;
import com.cantonopera.api.entity.Production;
import org.springframework.stereotype.Component;

@Component
public class ProductionMapper {

    public ProductionDTO toDto(Production p) {
        if (p == null) return null;
        return ProductionDTO.builder()
                .id(p.getId())
                .name(p.getName())
                .description(p.getDescription())
                .genre(p.getGenre())
                .duration(p.getDuration())
                .castInfo(p.getCastInfo())
                .director(p.getDirector())
                .build();
    }
}

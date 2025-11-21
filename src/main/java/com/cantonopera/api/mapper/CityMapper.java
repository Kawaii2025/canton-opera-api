package com.cantonopera.api.mapper;

import com.cantonopera.api.dto.CityDTO;
import com.cantonopera.api.entity.City;
import org.springframework.stereotype.Component;

@Component
public class CityMapper {

    public CityDTO toDto(City c) {
        if (c == null) return null;
        return CityDTO.builder()
                .id(c.getId())
                .name(c.getName())
                .province(c.getProvince())
                .description(c.getDescription())
                .isActive(c.getIsActive())
                .build();
    }

    public City toEntity(CityDTO dto) {
        if (dto == null) return null;
        City c = new City();
        c.setName(dto.getName());
        c.setProvince(dto.getProvince());
        c.setDescription(dto.getDescription());
        c.setIsActive(dto.getIsActive());
        return c;
    }
}

package com.cantonopera.api.mapper;

import com.cantonopera.api.dto.VenueDTO;
import com.cantonopera.api.entity.Venue;
import org.springframework.stereotype.Component;

@Component
public class VenueMapper {

    public VenueDTO toDto(Venue v) {
        if (v == null) return null;
        return VenueDTO.builder()
                .id(v.getId())
                .cityId(v.getCity() != null ? v.getCity().getId() : null)
                .cityName(v.getCity() != null ? v.getCity().getName() : null)
                .name(v.getName())
                .address(v.getAddress())
                .phone(v.getPhone())
                .capacity(v.getCapacity())
                .description(v.getDescription())
                .isActive(v.getIsActive())
                .build();
    }
}

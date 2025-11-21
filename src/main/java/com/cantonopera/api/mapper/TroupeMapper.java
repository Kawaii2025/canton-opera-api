package com.cantonopera.api.mapper;

import com.cantonopera.api.dto.TroupeDTO;
import com.cantonopera.api.entity.Troupe;
import org.springframework.stereotype.Component;

@Component
public class TroupeMapper {

    public TroupeDTO toDto(Troupe t) {
        if (t == null) return null;
        return TroupeDTO.builder()
                .id(t.getId())
                .name(t.getName())
                .cityId(t.getCity() != null ? t.getCity().getId() : null)
                .cityName(t.getCity() != null ? t.getCity().getName() : null)
                .description(t.getDescription())
                .contactPhone(t.getContactPhone())
                .contactEmail(t.getContactEmail())
                .establishedYear(t.getEstablishedYear())
                .isActive(t.getIsActive())
                .build();
    }
}

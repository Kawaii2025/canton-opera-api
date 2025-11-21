package com.cantonopera.api.mapper;

import com.cantonopera.api.dto.PerformanceDTO;
import com.cantonopera.api.entity.Performance;
import com.cantonopera.api.entity.PerformanceStatus;
import org.springframework.stereotype.Component;

/**
 * Performance 映射器：entity -> DTO（service 中负责关联验证/持久化）
 */
@Component
public class PerformanceMapper {

    public PerformanceDTO toDto(Performance p) {
        if (p == null) return null;
        return PerformanceDTO.builder()
                .id(p.getId())
                .cityId(p.getCity() != null ? p.getCity().getId() : null)
                .cityName(p.getCity() != null ? p.getCity().getName() : null)
                .venueId(p.getVenue() != null ? p.getVenue().getId() : null)
                .venueName(p.getVenue() != null ? p.getVenue().getName() : null)
                .troupeId(p.getTroupe() != null ? p.getTroupe().getId() : null)
                .troupeName(p.getTroupe() != null ? p.getTroupe().getName() : null)
                .productionId(p.getProduction() != null ? p.getProduction().getId() : null)
                .productionName(p.getProduction() != null ? p.getProduction().getName() : null)
                .performanceDate(p.getPerformanceDate())
                .startTime(p.getStartTime())
                .endTime(p.getEndTime())
                .ticketPrice(p.getTicketPrice())
                .availableSeats(p.getAvailableSeats())
                .status(p.getStatus() != null ? p.getStatus() : PerformanceStatus.DRAFT)
                .bookingUrl(p.getBookingUrl())
                .posterUrl(p.getPosterUrl())
                .notes(p.getNotes())
                .build();
    }
}

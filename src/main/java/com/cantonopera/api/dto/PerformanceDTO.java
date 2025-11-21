package com.cantonopera.api.dto;

import com.cantonopera.api.entity.PerformanceStatus;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

/**
 * 演出 DTO（返回给前端）
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PerformanceDTO {
    private Integer id;

    private Integer cityId;
    private String cityName;

    private Integer venueId;
    private String venueName;

    private Integer troupeId;
    private String troupeName;

    private Integer productionId;
    private String productionName;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate performanceDate;

    @JsonFormat(pattern = "HH:mm:ss")
    private LocalTime startTime;

    @JsonFormat(pattern = "HH:mm:ss")
    private LocalTime endTime;

    private BigDecimal ticketPrice;

    private Integer availableSeats;

    private PerformanceStatus status;

    private String bookingUrl;

    private String posterUrl;

    private String notes;
}

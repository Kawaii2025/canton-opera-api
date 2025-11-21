package com.cantonopera.api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 场地 DTO
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VenueDTO {
    private Integer id;
    private Integer cityId;
    private String cityName;
    private String name;
    private String address;
    private String phone;
    private Integer capacity;
    private String description;
    private Boolean isActive;
}

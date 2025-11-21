package com.cantonopera.api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 剧团 DTO
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TroupeDTO {
    private Integer id;
    private String name;
    private Integer cityId;
    private String cityName;
    private String description;
    private String contactPhone;
    private String contactEmail;
    private Integer establishedYear;
    private Boolean isActive;
}

package com.cantonopera.api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 城市 DTO（返回给前端）
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CityDTO {
    private Integer id;
    private String name;
    private String province;
    private String description;
    private Boolean isActive;
}

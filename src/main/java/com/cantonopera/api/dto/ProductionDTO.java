package com.cantonopera.api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 剧目 DTO
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductionDTO {
    private Integer id;
    private String name;
    private String description;
    private String genre;
    private Integer duration;
    private String castInfo;
    private String director;
}

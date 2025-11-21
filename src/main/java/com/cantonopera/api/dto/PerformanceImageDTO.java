package com.cantonopera.api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 演出图片 DTO
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PerformanceImageDTO {
    private Integer id;
    private Integer performanceId;
    private String imageUrl;
    private String imageType;
    private Integer displayOrder;
    private String createdAt;
}

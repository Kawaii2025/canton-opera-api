package com.cantonopera.api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 用户收藏 DTO
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserFavoriteDTO {
    private Integer id;
    private Integer userId;
    private Integer performanceId;
    private String createdAt;
}

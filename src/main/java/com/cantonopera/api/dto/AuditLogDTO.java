package com.cantonopera.api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

/**
 * 审计日志 DTO
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuditLogDTO {
    private Integer id;
    private Integer userId;
    private String tableName;
    private Integer recordId;
    private String operation;
    private Map<String,Object> oldValues;
    private Map<String,Object> newValues;
    private String createdAt;
}

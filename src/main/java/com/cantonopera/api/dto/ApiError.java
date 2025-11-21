package com.cantonopera.api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;
import java.util.List;

/**
 * 统一错误响应结构
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApiError {
    private int status;                 // HTTP 状态码
    private String error;               // 简短错误名 (e.g., "Bad Request")
    private String message;             // 友好错误信息
    private OffsetDateTime timestamp;   // 时间戳
    private String path;                // 请求路径
    private List<FieldError> fieldErrors; // 验证错误详细信息（可空）

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class FieldError {
        private String field;
        private String message;
    }
}

package com.cantonopera.api.entity;

/**
 * 演出状态枚举
 */
public enum PerformanceStatus {
    /**
     * 草稿
     */
    DRAFT("draft", "草稿"),

    /**
     * 已发布
     */
    PUBLISHED("published", "已发布"),

    /**
     * 已取消
     */
    CANCELLED("cancelled", "已取消"),

    /**
     * 已完成
     */
    COMPLETED("completed", "已完成");

    private final String code;
    private final String description;

    PerformanceStatus(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }
}
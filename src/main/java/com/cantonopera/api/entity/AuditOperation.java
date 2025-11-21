package com.cantonopera.api.entity;

/**
 * 审计操作类型枚举
 */
public enum AuditOperation {
    /**
     * 插入
     */
    INSERT("insert", "插入"),

    /**
     * 更新
     */
    UPDATE("update", "更新"),

    /**
     * 删除
     */
    DELETE("delete", "删除");

    private final String code;
    private final String description;

    AuditOperation(String code, String description) {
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
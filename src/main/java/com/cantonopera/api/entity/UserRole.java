package com.cantonopera.api.entity;

/**
 * 用户角色枚举
 */
public enum UserRole {
    /**
     * 管理员
     */
    ADMIN("admin", "管理员"),

    /**
     * 编辑
     */
    EDITOR("editor", "编辑"),

    /**
     * 查看者
     */
    VIEWER("viewer", "查看者");

    private final String code;
    private final String description;

    UserRole(String code, String description) {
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
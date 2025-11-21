package com.cantonopera.api.entity;

/**
 * 图片类型枚举
 */
public enum ImageType {
    /**
     * 海报
     */
    POSTER("poster", "海报"),

    /**
     * 场景照片
     */
    SCENE("scene", "场景"),

    /**
     * 其他
     */
    OTHER("other", "其他");

    private final String code;
    private final String description;

    ImageType(String code, String description) {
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
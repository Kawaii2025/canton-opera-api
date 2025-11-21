package com.cantonopera.api.exception;

/**
 * 冲突异常（HTTP 409），例如唯一约束违反
 */
public class ConflictException extends ApiException {
    public ConflictException(String message) { super(message); }
}

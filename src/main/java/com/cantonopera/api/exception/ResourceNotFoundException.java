package com.cantonopera.api.exception;

/**
 * 资源未找到异常（HTTP 404）
 */
public class ResourceNotFoundException extends ApiException {
    public ResourceNotFoundException(String message) { super(message); }
}

package com.cantonopera.api.exception;

/**
 * 请求错误（HTTP 400）
 */
public class BadRequestException extends ApiException {
    public BadRequestException(String message) { super(message); }
}

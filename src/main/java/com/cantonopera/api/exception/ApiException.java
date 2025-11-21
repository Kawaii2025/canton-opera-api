package com.cantonopera.api.exception;

/**
 * 通用运行时 API 异常基类（unchecked）
 */
public class ApiException extends RuntimeException {
    public ApiException() { super(); }
    public ApiException(String message) { super(message); }
    public ApiException(String message, Throwable cause) { super(message, cause); }
    public ApiException(Throwable cause) { super(cause); }
}

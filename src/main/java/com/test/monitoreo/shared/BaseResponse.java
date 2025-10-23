package com.test.monitoreo.shared;

public record BaseResponse<T> (
        String message,
        T data
){}
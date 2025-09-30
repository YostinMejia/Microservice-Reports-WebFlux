package co.com.pragma.errors.utils;

import lombok.Getter;

@Getter
public enum BusinessErrorCode implements ResponseMessage{
    INTERNAL_SERVER_ERROR("I500-00", "Internal Server Error");

    private final String businessCode;
    private final String message;

    BusinessErrorCode(String businessCode, String message) {
        this.businessCode = businessCode;
        this.message = message;
    }
}
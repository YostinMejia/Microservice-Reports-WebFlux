package co.com.pragma.api.util;

import co.com.pragma.errors.utils.ResponseMessage;
import lombok.Getter;

@Getter
public enum ResponseCode implements ResponseMessage {
    REPORT_CREATED("200-00", "Report created successfully");

    private final String businessCode;
    private final String message;

    ResponseCode(String businessCode, String message) {
        this.businessCode = businessCode;
        this.message = message;
    }
}
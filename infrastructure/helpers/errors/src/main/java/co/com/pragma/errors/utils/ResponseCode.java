package co.com.pragma.errors.utils;

import lombok.Getter;

@Getter
public enum ResponseCode implements ResponseMessage {
    LOAN_CREATED("201-00", "Loan created successfully");

    private final String businessCode;
    private final String message;

    ResponseCode(String businessCode, String message) {
        this.businessCode = businessCode;
        this.message = message;
    }
}
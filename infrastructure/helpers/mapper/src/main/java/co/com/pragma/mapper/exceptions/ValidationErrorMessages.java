package co.com.pragma.mapper.exceptions;

import co.com.pragma.errors.utils.ResponseMessage;
import lombok.Getter;

@Getter
public enum ValidationErrorMessages implements ResponseMessage {
    CREATE_LOAN_JSON_PARSE_FAILED("SQS Json parse failed", "B400-01");

    private final String message;
    private final String businessCode;

    ValidationErrorMessages(String message, String businessCode) {
        this.message = message;
        this.businessCode = businessCode;
    }

}
